package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUILotteryInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622890OOm implements InterfaceC622900OOn {
    public final LivePromotionCardArgs LIZ;

    @Override // X.InterfaceC622900OOn
    public final String getType() {
        return "coupon_group_widget";
    }

    public C622890OOm(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.LIZ = argument;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C623000OOx(context, this.LIZ);
    }

    @Override // X.InterfaceC622900OOn
    public final boolean LIZIZ(C621580OJl data) {
        ECUILotteryInfo lotteryInfo;
        boolean z;
        ECUICampaign campaign;
        Intrinsics.checkNotNullParameter(data, "data");
        ECUIPromotion eCUIPromotion = data.a;
        if ((eCUIPromotion.getBenefitLabels() != null && (!r0.isEmpty())) || ((lotteryInfo = eCUIPromotion.getLotteryInfo()) != null && lotteryInfo.getBenefitLabel() != null)) {
            z = true;
        } else {
            z = false;
        }
        try {
            if (C337870D6g.LIZIZ()) {
                if (z) {
                    return true;
                }
                ECUICampaign campaign2 = eCUIPromotion.getCampaign();
                if (campaign2 != null && campaign2.shouldShowLimitBuyV2()) {
                    return true;
                }
                ECUICampaign campaign3 = eCUIPromotion.getCampaign();
                if (campaign3 != null && campaign3.isLimitQuantityBuy()) {
                    return true;
                }
            } else {
                if (z) {
                    return true;
                }
                if (eCUIPromotion.isLimitBuy() && (campaign = eCUIPromotion.getCampaign()) != null && campaign.shouldShowLimitBuy()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.fac.ecl29", "shos", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZ(Context context, LruCache<String, InterfaceC622950OOs> lruCache) {
        return C622880OOl.LIZ(this, context, lruCache);
    }
}
