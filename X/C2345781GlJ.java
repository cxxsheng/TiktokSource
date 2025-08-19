package X;

import android.content.Context;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345781GlJ extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("ListShow");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        C2219541BnB<?> c2219541BnBLJJLI;
        C622090OLk c622090OLk;
        JSONObject jSONObject2 = jSONObject;
        if (context != null && jSONObject2 != null) {
            final String strOptString = jSONObject2.optString("room_id");
            String strOptString2 = jSONObject2.optString("room_unique_key");
            if (strOptString == null || strOptString.length() == 0) {
                this.LIZ.LIZ("room_id is null!");
            }
            final String str = null;
            if (!(obj instanceof C622090OLk) || (c622090OLk = (C622090OLk) obj) == null || (c2219541BnBLJJLI = c622090OLk.h) == null) {
                c2219541BnBLJJLI = ControllerCenter.LJIIIIZZ(strOptString, strOptString2).LJJLI();
            }
            if (jSONObject2.optBoolean("show_goods_list", false)) {
                if (c2219541BnBLJJLI != null) {
                    c2219541BnBLJJLI.sendEvent(new C2345251GkS(true));
                    if (interfaceC2346711Gmo != null) {
                        interfaceC2346711Gmo.onSuccess();
                        return;
                    }
                    return;
                }
                logE("cannot find ligoContext of controller");
                if (interfaceC2346711Gmo == null) {
                    return;
                }
                interfaceC2346711Gmo.onFail(0, "cannot find ligoContext of controller");
                return;
            }
            String strOptString3 = jSONObject2.optString("open_method");
            final String strOptString4 = jSONObject2.optString("coupon_id");
            final String strOptString5 = jSONObject2.optString("entry_name");
            final String strOptString6 = jSONObject2.optString("extra_entrance_info");
            Intrinsics.checkNotNull(strOptString6);
            if (strOptString6.length() <= 0) {
                strOptString6 = null;
            }
            String strOptString7 = jSONObject2.optString("unique_index");
            Intrinsics.checkNotNull(strOptString7);
            if (strOptString7.length() > 0) {
                str = strOptString7;
            }
            String strOptString8 = jSONObject2.optString("promotion_id");
            boolean zOptBoolean = jSONObject2.optBoolean("is_promotion_id", true);
            String strOptString9 = jSONObject2.optString("pass_through_params");
            String strOptString10 = jSONObject2.optString("related_info");
            String strOptString11 = jSONObject2.optString("source_btm_token");
            final JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("live_room_info");
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("event_params");
            PromotionListController promotionListControllerLJIIIIZZ = ControllerCenter.LJIIIIZZ(strOptString, strOptString2);
            Intrinsics.checkNotNull(strOptString3);
            promotionListControllerLJIIIIZZ.LLJLILLLLZIIL(context, strOptString3, new InterfaceC2346751Gms() { // from class: X.1Gmy
                @Override // X.InterfaceC2346751Gms
                public final String LIZ() {
                    return strOptString6;
                }

                @Override // X.InterfaceC2346751Gms
                public final String LIZIZ() {
                    return str;
                }

                @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                public final String entryName() {
                    return strOptString5;
                }

                @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
                public final String getCouponId() {
                    return strOptString4;
                }
            }, new C2345541Gkv(strOptString8, zOptBoolean, strOptString9, strOptString10, strOptString11, new ILiveRoomInfo() { // from class: X.0OIw
                @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                public final String broadcastId() {
                    String strOptString12 = jSONObjectOptJSONObject.optString("broadcast_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                    return strOptString12;
                }

                @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                public final String broadcastSecId() {
                    String strOptString12 = jSONObjectOptJSONObject.optString("broadcast_sec_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                    return strOptString12;
                }

                @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                public final String roomId() {
                    String strOptString12 = jSONObjectOptJSONObject.optString("room_id");
                    Intrinsics.checkNotNull(strOptString12);
                    if (strOptString12.length() <= 0) {
                        String str2 = strOptString;
                        Intrinsics.checkNotNull(str2);
                        return str2;
                    }
                    return strOptString12;
                }
            }, jSONObjectOptJSONObject2), false, null, null, null);
            if (interfaceC2346711Gmo == null) {
                return;
            }
            interfaceC2346711Gmo.onSuccess();
            return;
        }
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onFail(0, "context or params is null");
        }
        logE("context or params is null");
    }
}
