package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponLargeCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986890bgC {
    public static final boolean LIZIZ(NearbyC2CardData nearbyC2CardData) {
        Aweme aweme;
        GrouponLargeCard grouponLargeCard;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null || (grouponLargeCard = aweme.grouponLargeCard) == null || grouponLargeCard.getCardType() != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(NearbyC2CardData nearbyC2CardData) {
        Aweme aweme;
        GrouponLargeCard grouponLargeCard;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null || (grouponLargeCard = aweme.grouponLargeCard) == null || grouponLargeCard.getCardType() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(Aweme aweme) {
        GrouponLargeCard grouponLargeCard;
        if (aweme == null || (grouponLargeCard = aweme.grouponLargeCard) == null || grouponLargeCard.getCardType() != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Aweme aweme) {
        GrouponLargeCard grouponLargeCard;
        if (aweme == null || (grouponLargeCard = aweme.grouponLargeCard) == null || grouponLargeCard.getCardType() != 1) {
            return false;
        }
        return true;
    }

    public static final NearbyC2CardType LIZ(NearbyC2CardData nearbyC2CardData) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Intrinsics.checkNotNullParameter(nearbyC2CardData, "<this>");
        Aweme aweme = nearbyC2CardData.getAweme();
        Boolean boolValueOf5 = null;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isLive());
        } else {
            boolValueOf = null;
        }
        if (!C547560LSt.LIZLLL(boolValueOf, false) && C984760bcl.LIZJ(nearbyC2CardData)) {
            C1910480zhr cardStyle = nearbyC2CardData.getCardStyle();
            if (cardStyle != null && cardStyle.LIZ() == GrouponColumn.FULL.getValue()) {
                return NearbyC2CardType.LYNX_FULL_CARD;
            }
            return NearbyC2CardType.LYNX_CARD;
        }
        if (C984760bcl.LIZIZ(nearbyC2CardData)) {
            C1910480zhr cardStyle2 = nearbyC2CardData.getCardStyle();
            if (cardStyle2 != null && cardStyle2.LIZ() == GrouponColumn.DUAL.getValue()) {
                return NearbyC2CardType.DIAMOND_DUAL_CARD;
            }
            return NearbyC2CardType.DIAMOND_FULL_CARD;
        }
        if (LIZJ(nearbyC2CardData)) {
            return NearbyC2CardType.FULL_VIDEO_CARD;
        }
        if (LIZIZ(nearbyC2CardData)) {
            Aweme aweme2 = nearbyC2CardData.getAweme();
            if (aweme2 != null) {
                boolValueOf4 = Boolean.valueOf(aweme2.isLive());
            } else {
                boolValueOf4 = null;
            }
            if (C547560LSt.LIZLLL(boolValueOf4, false)) {
                return NearbyC2CardType.FULL_LIVE_CARD;
            }
        }
        Aweme aweme3 = nearbyC2CardData.getAweme();
        if (aweme3 != null) {
            boolValueOf2 = Boolean.valueOf(aweme3.isLive());
        } else {
            boolValueOf2 = null;
        }
        if (!C547560LSt.LIZLLL(boolValueOf2, false) && !C984760bcl.LIZJ(nearbyC2CardData) && !C984760bcl.LIZIZ(nearbyC2CardData)) {
            return NearbyC2CardType.VIDEO_CARD;
        }
        if (!LIZIZ(nearbyC2CardData)) {
            Aweme aweme4 = nearbyC2CardData.getAweme();
            if (aweme4 != null) {
                boolValueOf3 = Boolean.valueOf(aweme4.isLive());
            } else {
                boolValueOf3 = null;
            }
            if (C547560LSt.LIZLLL(boolValueOf3, false) && !C997120bwh.LIZIZ(nearbyC2CardData.getAweme())) {
                return NearbyC2CardType.LIVE_CARD;
            }
        }
        Aweme aweme5 = nearbyC2CardData.getAweme();
        if (aweme5 != null) {
            boolValueOf5 = Boolean.valueOf(aweme5.isLive());
        }
        if (C547560LSt.LIZLLL(boolValueOf5, false) && C997120bwh.LIZIZ(nearbyC2CardData.getAweme())) {
            return NearbyC2CardType.LIVE_ACTIVITY_CARD;
        }
        return NearbyC2CardType.VIDEO_CARD;
    }
}
