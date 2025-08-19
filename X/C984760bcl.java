package X;

import android.text.TextUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984760bcl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C983400baZ c983400baZ) {
        String str;
        String schema;
        String cardData = null;
        if (c983400baZ != null) {
            str = c983400baZ.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
            NearbyC2DynamicCard nearbyC2DynamicCard = c983400baZ.LIZ;
            if (nearbyC2DynamicCard != null) {
                schema = nearbyC2DynamicCard.getSchema();
            } else {
                schema = null;
            }
            if (!TextUtils.isEmpty(schema)) {
                NearbyC2DynamicCard nearbyC2DynamicCard2 = c983400baZ.LIZ;
                if (nearbyC2DynamicCard2 != null) {
                    cardData = nearbyC2DynamicCard2.getCardData();
                }
                if (!TextUtils.isEmpty(cardData)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(NearbyC2CardData nearbyC2CardData) {
        String cardSubType;
        String schema;
        String cardData = null;
        if (nearbyC2CardData != null) {
            cardSubType = nearbyC2CardData.getCardSubType();
        } else {
            cardSubType = null;
        }
        if (Intrinsics.areEqual(cardSubType, NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
            NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
            if (nearbyC2DynamicCard != null) {
                schema = nearbyC2DynamicCard.getSchema();
            } else {
                schema = null;
            }
            if (!TextUtils.isEmpty(schema)) {
                NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard2 != null) {
                    cardData = nearbyC2DynamicCard2.getCardData();
                }
                if (!TextUtils.isEmpty(cardData)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(NearbyC2CardData nearbyC2CardData) {
        boolean z;
        String schema;
        String cardSubType;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null && nearbyC2DynamicCard.getRenderType() == 1001) {
            z = true;
        } else {
            z = false;
        }
        String cardData = null;
        if (!z) {
            if (nearbyC2CardData != null) {
                cardSubType = nearbyC2CardData.getCardSubType();
            } else {
                cardSubType = null;
            }
            if (!Intrinsics.areEqual(cardSubType, NearbyC2CardSubType.FeedLynxCard.getSubType())) {
                return false;
            }
        }
        NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
        if (nearbyC2DynamicCard2 != null) {
            schema = nearbyC2DynamicCard2.getSchema();
        } else {
            schema = null;
        }
        if (!TextUtils.isEmpty(schema)) {
            NearbyC2DynamicCard nearbyC2DynamicCard3 = nearbyC2CardData.getNearbyC2DynamicCard();
            if (nearbyC2DynamicCard3 != null) {
                cardData = nearbyC2DynamicCard3.getCardData();
            }
            if (!TextUtils.isEmpty(cardData)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
