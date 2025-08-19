package X;

import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622120OLn extends AbstractC621950OKw {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C622120OLn(String eventName, C622090OLk c622090OLk) {
        Function0<LivePromotionPageRoomInfo> function0;
        LivePromotionPageRoomInfo livePromotionPageRoomInfoInvoke;
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LIZLLL("source_page", C622130OLo.LJIILLIIL());
        LIZLLL("ecom_entrance_form", "live_list_card");
        LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
        LIZLLL("group_id", C622130OLo.LJIIJJI("group_id"));
        LIZLLL("carrier_source", C622130OLo.LJFF());
        LIZLLL("source_method", C622130OLo.LJI());
        LIZLLL("enter_from_merge", C622130OLo.LJFF());
        LIZLLL("enter_method", C622130OLo.LJIIJJI("enter_method"));
        LIZLLL("room_id", C622130OLo.LJIIJJI("room_id"));
        LIZLLL("action_type", C622130OLo.LJIIJJI("action_type"));
        LIZLLL("request_id", C622130OLo.LJIIJJI("request_id"));
        LIZLLL("screen_type", C622130OLo.LJIILJJIL(null, null));
        if (c622090OLk != null && (function0 = c622090OLk.d) != null && (livePromotionPageRoomInfoInvoke = function0.invoke()) != null) {
            LIZLLL("room_type", String.valueOf(livePromotionPageRoomInfoInvoke.getRoomType()));
            LIZLLL("instant_room_type", String.valueOf(livePromotionPageRoomInfoInvoke.getInstantRoomType()));
            String receiveAddressId = livePromotionPageRoomInfoInvoke.getReceiveAddressId();
            if (receiveAddressId != null) {
                LIZLLL("receive_address_id", receiveAddressId);
            }
            String addressType = livePromotionPageRoomInfoInvoke.getAddressType();
            if (addressType != null) {
                LIZLLL("address_type", addressType);
            }
            String addressStrategy = livePromotionPageRoomInfoInvoke.getAddressStrategy();
            if (addressStrategy != null) {
                LIZLLL("address_strategy_type", addressStrategy);
            }
        }
    }
}
