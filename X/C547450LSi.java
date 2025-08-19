package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.LifeMallFeedInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547450LSi {
    public static final boolean LIZIZ(NearbyC2CardData nearbyC2CardData) {
        LifeMallFeedInfo lifeMallFeedInfo;
        if (nearbyC2CardData != null) {
            Aweme aweme = nearbyC2CardData.getAweme();
            if (aweme != null && (lifeMallFeedInfo = aweme.lifeMallFeedInfo) != null) {
                return lifeMallFeedInfo.getAbsoluteIndex();
            }
            NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
            if (nearbyC2DynamicCard != null) {
                return nearbyC2DynamicCard.getAbsoluteIndex();
            }
            return false;
        }
        return false;
    }

    public static final Integer LIZ(NearbyC2CardData nearbyC2CardData) {
        Intrinsics.checkNotNullParameter(nearbyC2CardData, "<this>");
        Aweme aweme = nearbyC2CardData.getAweme();
        if (aweme != null) {
            LifeMallFeedInfo lifeMallFeedInfo = aweme.lifeMallFeedInfo;
            if (lifeMallFeedInfo == null) {
                return null;
            }
            return lifeMallFeedInfo.getInsertPosition();
        }
        NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
        if (nearbyC2DynamicCard == null) {
            return null;
        }
        return Integer.valueOf(nearbyC2DynamicCard.getCardIndex());
    }

    public static final void LIZJ(int i, NearbyC2CardData nearbyC2CardData) {
        LifeMallFeedInfo lifeMallFeedInfo;
        Intrinsics.checkNotNullParameter(nearbyC2CardData, "<this>");
        Aweme aweme = nearbyC2CardData.getAweme();
        if (aweme != null && (lifeMallFeedInfo = aweme.lifeMallFeedInfo) != null) {
            lifeMallFeedInfo.setInsertPosition(Integer.valueOf(i));
        }
        NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
        if (nearbyC2DynamicCard != null) {
            nearbyC2DynamicCard.setCardIndex(i);
        }
    }
}
