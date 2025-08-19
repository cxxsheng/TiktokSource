package X;

import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.IAddToCartEntranceInfo;
import com.bytedance.android.ec.common.api.jump.model.IEntranceInfo;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622090OLk extends AbsBaseParams implements IEntranceInfo, IAddToCartEntranceInfo {
    public final String a;
    public final String b;
    public final Function0<Boolean> c;
    public final Function0<LivePromotionPageRoomInfo> d;
    public final Map<String, String> e;
    public final Function1<ISkuPanelService, Unit> f;
    public final Function0<Boolean> g;
    public C2219541BnB<?> h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C622090OLk)) {
            return false;
        }
        C622090OLk c622090OLk = (C622090OLk) obj;
        return Intrinsics.areEqual(this.a, c622090OLk.a) && Intrinsics.areEqual(this.b, c622090OLk.b) && Intrinsics.areEqual(this.c, c622090OLk.c) && Intrinsics.areEqual(this.d, c622090OLk.d) && Intrinsics.areEqual(this.e, c622090OLk.e) && Intrinsics.areEqual(this.f, c622090OLk.f) && Intrinsics.areEqual(this.g, c622090OLk.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        Map<String, String> map = this.e;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Function1<ISkuPanelService, Unit> function1 = this.f;
        int iHashCode4 = (iHashCode3 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Boolean> function0 = this.g;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionListParams(liveListChannel=");
        sb.append(this.a);
        sb.append(", extraEntranceInfoJson=");
        sb.append(this.b);
        sb.append(", isShowing=");
        sb.append(this.c);
        sb.append(", pageRoomInfo=");
        sb.append(this.d);
        sb.append(", schemaEventParams=");
        sb.append(this.e);
        sb.append(", setSkuPanelService=");
        sb.append(this.f);
        sb.append(", isInstantStoreFusion=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IAddToCartEntranceInfo
    public final JSONObject addToCartEntranceInfo() {
        return new JSONObject();
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IEntranceInfo
    public final JSONObject entranceInfo() throws JSONException {
        EcomEntranceForm ecomEntranceForm;
        String ecomSceneId;
        Map<String, String> ecomLiveParamsEventParams;
        String sourcePage;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObject = new JSONObject();
        PageParams pageParams = (PageParams) getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        if (pageParams == null || (ecomEntranceForm = pageParams.getEcomEntranceForm()) == null) {
            ecomEntranceForm = EcomEntranceForm.Default.INSTANCE;
        }
        LiveRoomParams liveRoomParams = (LiveRoomParams) getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        String str = this.b;
        if (str != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(str)) != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.put(next, jSONObjectOrNull.opt(next));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ju.mo.pro54", "enti", "java/lang/Exception", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                }
            }
        }
        try {
            jSONObject.put("enter_from", "live");
            if (liveRoomParams != null) {
                sourcePage = liveRoomParams.getSourcePage();
            } else {
                sourcePage = null;
            }
            jSONObject.put("category_name", sourcePage);
            jSONObject.put("carrier_type", ecomEntranceForm.getValue());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ju.mo.pro54", "enti", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e2);
        }
        if (liveRoomParams != null && (ecomLiveParamsEventParams = liveRoomParams.getEcomLiveParamsEventParams()) != null) {
            for (Map.Entry<String, String> entry : ecomLiveParamsEventParams.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.ju.mo.pro54", "enti", "java/lang/Exception", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e3);
                }
            }
        }
        try {
            jSONObject.put("live_list_channel", this.a);
            if (liveRoomParams == null || (ecomSceneId = liveRoomParams.getEcomSceneId()) == null) {
                ecomSceneId = "1001";
            }
            jSONObject.put("ecom_scene_id", ecomSceneId);
            return jSONObject;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.liv.ju.mo.pro54", "enti", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e4);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C622090OLk(String str, String str2, Function0<Boolean> isShowing, Function0<LivePromotionPageRoomInfo> pageRoomInfo, Map<String, String> map, Function1<? super ISkuPanelService, Unit> function1, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(isShowing, "isShowing");
        Intrinsics.checkNotNullParameter(pageRoomInfo, "pageRoomInfo");
        this.a = str;
        this.b = str2;
        this.c = isShowing;
        this.d = pageRoomInfo;
        this.e = map;
        this.f = function1;
        this.g = function0;
    }
}
