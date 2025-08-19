package X;

import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.common.monitor.business.SkuBusinessMonitor;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAddCartChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataAptChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataBuyNowChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataOpenSkuChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataPageShowChain;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenPoint;
import com.bytedance.android.shopping.sku.common.monitor.fps.SkuYataFpsMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Dgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349900Dgv {
    public static C349920Dgx LIZIZ(String str) {
        return (C349920Dgx) ((LinkedHashMap) C349920Dgx.LJIIL).get(str);
    }

    public static void LIZ(SkuAbilityType skuPageType, SkuParams skuParams, boolean z) throws JSONException {
        String str;
        List<BcmRawChain.Item> list;
        Intrinsics.checkNotNullParameter(skuPageType, "skuPageType");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        C349920Dgx c349920Dgx = new C349920Dgx(skuPageType, skuParams, z);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C349920Dgx.LJIIL.put(string, c349920Dgx);
        skuParams.setMonitorId(string);
        boolean zLIZ = SkuPerformanceOpt.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
        jSONObject.put("page_type", skuPageType.getValue());
        jSONObject.put("scene_type", skuParams.getSceneType());
        jSONObject.put("action_type", skuParams.getActionType());
        jSONObject.put("rd_tag", skuParams.getProcessMonitorRdTag());
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_single_sku", str);
        jSONObject.put("biz_identifier", skuParams.getBizIdentifier());
        SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor = new SkuYataFirstScreenDurationMonitor(skuParams.getMonitorId(), C280700Asb.LIZ(jSONObject));
        c349920Dgx.LIZIZ = skuYataFirstScreenDurationMonitor;
        SkuYataFirstScreenDurationMonitor.LIZ(skuYataFirstScreenDurationMonitor, SkuYataFirstScreenPoint.START);
        c349920Dgx.LIZJ = new SkuBusinessMonitor(C280700Asb.LIZ(jSONObject));
        String monitorId = skuParams.getMonitorId();
        if (monitorId == null) {
            monitorId = "";
        }
        JSONObject baseParams = C280700Asb.LIZ(jSONObject);
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        C349910Dgw c349910Dgw = new C349910Dgw(baseParams);
        C349910Dgw.LIZIZ.put(monitorId, c349910Dgw);
        c349920Dgx.LIZLLL = c349910Dgw;
        c349920Dgx.LJ = new SkuYataFpsMonitor(skuParams, C280700Asb.LIZ(jSONObject));
        c349920Dgx.LJI = new SkuYataAptChain(skuParams);
        c349920Dgx.LJII = new SkuYataPageShowChain(C280700Asb.LIZ(jSONObject));
        if (zLIZ) {
            String jSONString = null;
            BcmRawChain bcmRawChainLIZ = BcmSDK.LIZ(null, CollectionsKt__CollectionsKt.arrayListOf("ecom_entrance"), 20);
            if (bcmRawChainLIZ != null && (list = bcmRawChainLIZ.getList()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BcmRawChain.Item) it.next()).getBtm());
                }
                jSONString = ECHybridGsonUtilKt.toJSONString(arrayList);
            }
            jSONObject.put("btm_list", jSONString);
        }
        c349920Dgx.LJFF = new SkuYataAddCartChain(C280700Asb.LIZ(jSONObject), zLIZ);
        c349920Dgx.LJIIIIZZ = new SkuYataOpenSkuChain(C280700Asb.LIZ(jSONObject), zLIZ);
        c349920Dgx.LJIIIZ = new SkuYataBuyNowChain(C280700Asb.LIZ(jSONObject), zLIZ);
    }
}
