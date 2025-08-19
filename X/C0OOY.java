package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOY implements InterfaceC622900OOn {
    public final LivePromotionCardArgs LIZ;

    @Override // X.InterfaceC622900OOn
    public final String getType() {
        return "seckill_bar_widget";
    }

    public C0OOY(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.LIZ = argument;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0OOZ(context, this.LIZ);
    }

    @Override // X.InterfaceC622900OOn
    public final boolean LIZIZ(C621580OJl data) {
        ECUICampaign campaign;
        ECUICampaign campaign2;
        Intrinsics.checkNotNullParameter(data, "data");
        ECUIPromotion eCUIPromotion = data.a;
        if (eCUIPromotion.isPriceDeduce() || (campaign = eCUIPromotion.getCampaign()) == null || !Intrinsics.areEqual(campaign.isRealSeckill(), Boolean.TRUE) || (campaign2 = eCUIPromotion.getCampaign()) == null || !campaign2.inCampaignTime()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZ(Context context, LruCache<String, InterfaceC622950OOs> lruCache) {
        return C622880OOl.LIZ(this, context, lruCache);
    }
}
