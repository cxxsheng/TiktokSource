package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.android.ec.model.response.ECCarouselData;
import com.bytedance.android.ec.model.response.ECSalePointCarouselData;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECTagAndSalePointWidget;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOV implements InterfaceC622900OOn {
    public final LivePromotionCardArgs LIZ;

    @Override // X.InterfaceC622900OOn
    public final String getType() {
        return "recommend_sales_point";
    }

    public C0OOV(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.LIZ = argument;
    }

    @Override // X.InterfaceC622900OOn
    public final boolean LIZIZ(C621580OJl data) {
        boolean z;
        List<ECCarouselData> data2;
        Intrinsics.checkNotNullParameter(data, "data");
        ECSalePointCarouselData eCSalePointCarouselData = data.a.recommendPointData;
        if (eCSalePointCarouselData != null && (data2 = eCSalePointCarouselData.getData()) != null && !data2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ECTagAndSalePointWidget eCTagAndSalePointWidget = new ECTagAndSalePointWidget(context, true, 12);
        eCTagAndSalePointWidget.setArgument(this.LIZ);
        return eCTagAndSalePointWidget;
    }

    @Override // X.InterfaceC622900OOn
    public final InterfaceC622950OOs LIZ(Context context, LruCache<String, InterfaceC622950OOs> lruCache) {
        return C622880OOl.LIZ(this, context, lruCache);
    }
}
