package X;

import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DNQ {
    public static final FeedCard LIZ(MixedFeedCard mixedFeedCard) {
        Intrinsics.checkNotNullParameter(mixedFeedCard, "<this>");
        FeedCard feedCard = new FeedCard();
        feedCard.setType(feedCard.getType());
        feedCard.setProduct(mixedFeedCard.getPromotion());
        feedCard.setExtra(feedCard.getExtra());
        return feedCard;
    }
}
