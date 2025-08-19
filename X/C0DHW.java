package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DHW, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DHW {
    public static final Map<String, String> LIZIZ(String str) {
        JSONObject jSONObjectOrNull;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str)) != null) {
            String strOptString = jSONObjectOrNull.optString("anchor_detail_info");
            if (!TextUtils.isEmpty(strOptString)) {
                Intrinsics.checkNotNull(strOptString);
                linkedHashMap.put("anchor_detail_info", strOptString);
            }
            String strOptString2 = jSONObjectOrNull.optString("is_label_show");
            if (!TextUtils.isEmpty(strOptString2)) {
                Intrinsics.checkNotNull(strOptString2);
                linkedHashMap.put("is_label_show", strOptString2);
            }
            String strOptString3 = jSONObjectOrNull.optString("sellpoint_bp_video");
            if (!TextUtils.isEmpty(strOptString3)) {
                Intrinsics.checkNotNull(strOptString3);
                linkedHashMap.put("sellpoint_bp_video", strOptString3);
            }
        }
        return linkedHashMap;
    }

    public static final String LIZJ(C0DE8 c0de8) {
        boolean z;
        C0DHV c0dhvLJIIIIZZ;
        C0DCO c0dcoLJIIJJI;
        List<Promotion> listLJII;
        String productId;
        PromotionProductBaseStruct baseInfo;
        C0DHV c0dhvLJIIIIZZ2;
        if (c0de8 != null && (c0dhvLJIIIIZZ2 = c0de8.LJIIIIZZ()) != null && c0dhvLJIIIIZZ2.LJIIZILJ() == 12) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) == null || (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) == null || (listLJII = c0dcoLJIIJJI.LJII()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
        Iterator<T> it = listLJII.iterator();
        while (it.hasNext()) {
            PromotionProductStruct promotionInfo = ((Promotion) it.next()).getPromotionInfo();
            if (promotionInfo != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                productId = baseInfo.getProductId();
            } else {
                productId = null;
            }
            arrayList.add(productId);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{0:");
        sb.append((String) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0));
        sb.append(",1:");
        sb.append((String) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1));
        sb.append(",2:");
        sb.append((String) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static final void LIZ(BaseMetricsEvent baseMetricsEvent, String str) {
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(baseMetricsEvent, "<this>");
        if (str != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                    String str2 = next;
                    String strOptString = jSONObjectOrNull.optString(str2);
                    InterfaceC330220CqH.LIZ.getClass();
                    baseMetricsEvent.appendParam(str2, strOptString, C330200CqF.LIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ev.fee226", "apentip", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    return;
                }
            }
        }
    }
}
