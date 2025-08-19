package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCarouselData;
import com.bytedance.android.ec.model.response.ECSalePointCarouselData;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECTagAndSalePointWidget;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOS implements InterfaceC622900OOn {
    public final LivePromotionCardArgs LIZ;

    @Override // X.InterfaceC622900OOn
    public final String getType() {
        return "tag_and_sales_point";
    }

    public C0OOS(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.LIZ = argument;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECTagAndSalePointWidget eCTagAndSalePointWidget = new ECTagAndSalePointWidget(context, false, 14);
        eCTagAndSalePointWidget.setArgument(this.LIZ);
        return eCTagAndSalePointWidget;
    }

    @Override // X.InterfaceC622900OOn
    public final boolean LIZIZ(C621580OJl data) {
        List<ECCarouselData> data2;
        Intrinsics.checkNotNullParameter(data, "data");
        ECUIPromotion eCUIPromotion = data.a;
        if (eCUIPromotion.isFindGoods() || eCUIPromotion.isAuction() || StringUtilsKt.isNonNullOrEmpty(eCUIPromotion.getLotteryElasticTitleText())) {
            return true;
        }
        ECSalePointCarouselData realSalePointCarouselData = eCUIPromotion.getRealSalePointCarouselData();
        if (realSalePointCarouselData != null && (data2 = realSalePointCarouselData.getData()) != null && !data2.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZ(Context context, LruCache<String, InterfaceC622950OOs> lruCache) {
        return C622880OOl.LIZ(this, context, lruCache);
    }
}
