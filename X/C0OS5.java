package X;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PageParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0OS5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OS5 {
    public static final C0OS5 LIZ = new C0OS5();

    public static void LIZ(Context context, BtmModel btmModel, PromotionParams promotionParams, InterfaceC623520OQx interfaceC623520OQx, String str) {
        EcomEntranceForm ecomEntranceForm;
        Map<String, String> mapLJFF;
        String value;
        String roomId;
        C0OXX c0oxxLIZIZ;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value2;
        Long l;
        Function0<String> screenType;
        String strInvoke;
        C0OXX c0oxxLIZIZ2;
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("open_new_bid", null, true, null, null, null);
        }
        if (context == null) {
            if (interfaceC623520OQx != null && (c0oxxLIZIZ2 = interfaceC623520OQx.LIZIZ("open_new_bid", "context_is_null", false, null, null, null)) != null) {
                c0oxxLIZIZ2.LIZLLL(false);
                return;
            }
            return;
        }
        LiveRoomParams liveRoomParams = (LiveRoomParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        PageParams pageParams = (PageParams) promotionParams.getParamsModel(Reflection.getOrCreateKotlinClass(PageParams.class));
        String roomUniqueKey = null;
        if (pageParams != null) {
            ecomEntranceForm = pageParams.getEcomEntranceForm();
        } else {
            ecomEntranceForm = null;
        }
        String str2 = "";
        if (liveRoomParams != null) {
            mapLJFF = new C622230OLy("", liveRoomParams).LJFF();
        } else {
            mapLJFF = null;
        }
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (mapLJFF != null) {
            for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        if (ecomEntranceForm != null) {
            value = ecomEntranceForm.getValue();
        } else {
            value = null;
        }
        jSONObject2.put("ecom_entrance_form", value);
        jSONObject2.put("product_id", promotionParams.a.getProductId());
        if (liveRoomParams != null && (screenType = liveRoomParams.getScreenType()) != null && (strInvoke = screenType.invoke()) != null) {
            str2 = strInvoke;
        }
        jSONObject2.put("screen_type", str2);
        jSONObject.put("ecom_live_lynx_log_data", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("product_id", promotionParams.a.getProductId());
        jSONObject3.put("order_log_data", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        if (mapLJFF != null) {
            for (Map.Entry<String, String> entry2 : mapLJFF.entrySet()) {
                jSONObject5.put(entry2.getKey(), entry2.getValue());
            }
        }
        jSONObject3.put("order_entrance_info", Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5)));
        jSONObject.put("ecom_live_lynx_data", jSONObject3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        urlBuilderV2.addOrReplaceParam("mega_object", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (liveRoomParams != null) {
            roomId = liveRoomParams.getRoomId();
            roomUniqueKey = liveRoomParams.getRoomUniqueKey();
        } else {
            roomId = null;
        }
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(roomId, roomUniqueKey).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value2 = interfaceC1702306eoEl1.getValue()) != null && (l = value2.LIZ) != null) {
            urlBuilderV2.addOrReplaceParam("local_watch_duration", SystemClock.elapsedRealtime() - l.longValue());
        }
        BtmUtilsKt.LIZ(btmModel, promotionParams.getChainParams());
        BtmUtilsKt.LIZJ(urlBuilderV2, btmModel);
        String strBuild = urlBuilderV2.build();
        TransmitHandler transmitHandler = C0OP7.LIZ;
        C625110OXa.LIZIZ(context, strBuild);
        if (interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("open_new_bid", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bid_schema", strBuild)), null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
    }
}
