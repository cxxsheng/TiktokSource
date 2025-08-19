package Y;

import X.C2340031Gc2;
import X.C2340471Gck;
import X.ViewOnAttachStateChangeListenerC2343071Ggw;
import android.content.Context;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.TicketInfo;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.model.AutoCollectCouponResponse;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AConsumerS149S0300000_51 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS149S0300000_51 aConsumerS149S0300000_51, Object obj) {
        String str;
        String string;
        ((ViewOnAttachStateChangeListenerC2343071Ggw) aConsumerS149S0300000_51.l0).j2((LiveGoodsShelvesCard) aConsumerS149S0300000_51.l1, false);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((ViewOnAttachStateChangeListenerC2343071Ggw) aConsumerS149S0300000_51.l0).a;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aConsumerS149S0300000_51.l2;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340031Gc2.LIZIZ(str, "project_card", "card", "3002", "fail", "error", linkedHashMap);
    }

    public static final void accept$0(AConsumerS149S0300000_51 aConsumerS149S0300000_51, Object obj) {
        String statusMsg;
        String str;
        String str2;
        String string;
        Integer statusCode;
        AutoCollectCouponResponse autoCollectCouponResponse = (AutoCollectCouponResponse) obj;
        if (autoCollectCouponResponse != null) {
            statusMsg = autoCollectCouponResponse.getStatusMsg();
        } else {
            statusMsg = null;
        }
        if (autoCollectCouponResponse != null && (statusCode = autoCollectCouponResponse.getStatusCode()) != null && statusCode.intValue() == 0) {
            ((ViewOnAttachStateChangeListenerC2343071Ggw) aConsumerS149S0300000_51.l0).j2((LiveGoodsShelvesCard) aConsumerS149S0300000_51.l1, true);
            Lazy lazy = ToastUtils.LIZ;
            Context context = ((ViewOnAttachStateChangeListenerC2343071Ggw) aConsumerS149S0300000_51.l0).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
            ToastUtils.LIZ(context, C2340471Gck.LIZIZ(R.string.__res_0x7f115273), 1);
            str = "success";
        } else {
            ((ViewOnAttachStateChangeListenerC2343071Ggw) aConsumerS149S0300000_51.l0).j2((LiveGoodsShelvesCard) aConsumerS149S0300000_51.l1, false);
            str = "fail";
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = ((ViewOnAttachStateChangeListenerC2343071Ggw) aConsumerS149S0300000_51.l0).a;
        if (liveGoodsShelvesViewModel == null || (str2 = liveGoodsShelvesViewModel.a) == null) {
            str2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TicketInfo ticketInfo = (TicketInfo) aConsumerS149S0300000_51.l2;
        String ticketMerchantId = ticketInfo.getTicketMerchantId();
        if (ticketMerchantId != null) {
            linkedHashMap.put("coupon_id", ticketMerchantId);
        }
        Integer couponTypeNumber = ticketInfo.getCouponTypeNumber();
        if (couponTypeNumber != null && (string = couponTypeNumber.toString()) != null) {
            linkedHashMap.put("coupon_type", string);
        }
        C2340031Gc2.LIZIZ(str2, "project_card", "card", "3002", str, statusMsg, linkedHashMap);
    }

    public AConsumerS149S0300000_51(ViewOnAttachStateChangeListenerC2343071Ggw viewOnAttachStateChangeListenerC2343071Ggw, LiveGoodsShelvesCard liveGoodsShelvesCard, TicketInfo ticketInfo, int i) {
        this.$t = i;
        this.l0 = viewOnAttachStateChangeListenerC2343071Ggw;
        this.l1 = liveGoodsShelvesCard;
        this.l2 = ticketInfo;
    }
}
