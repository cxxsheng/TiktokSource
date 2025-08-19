package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;

/* renamed from: X.0brp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994100brp {
    public static final C994120brr LIZ(NearbyC2CardData nearbyC2CardData, int i, int i2, int i3) {
        String authorUid;
        PoiStruct poiStruct;
        String poiId;
        String strLIZIZ;
        String strLIZLLL;
        String strLJ;
        String strLJFF;
        String str = null;
        if (nearbyC2CardData == null) {
            return null;
        }
        C994120brr c994120brr = new C994120brr();
        NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
        if (nearbyC2DynamicCard != null) {
            c994120brr.LJ(nearbyC2DynamicCard.getCardType());
            c994120brr.LJFF(nearbyC2DynamicCard.getAwemeId());
            c994120brr.LJIIIZ(nearbyC2DynamicCard.getRoomId());
            C994140brt cardContextInfo = nearbyC2DynamicCard.getCardContextInfo();
            if (cardContextInfo == null || (poiId = cardContextInfo.LIZJ()) == null) {
                poiId = nearbyC2DynamicCard.getPoiId();
            }
            c994120brr.LJII(poiId);
            c994120brr.LJIIIIZZ(nearbyC2DynamicCard.getProductId());
            C994140brt cardContextInfo2 = nearbyC2DynamicCard.getCardContextInfo();
            if (cardContextInfo2 != null) {
                strLIZIZ = cardContextInfo2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            c994120brr.LJI(strLIZIZ);
            C994140brt cardContextInfo3 = nearbyC2DynamicCard.getCardContextInfo();
            if (cardContextInfo3 != null) {
                strLIZLLL = cardContextInfo3.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            c994120brr.LJIIJJI(strLIZLLL);
            C994140brt cardContextInfo4 = nearbyC2DynamicCard.getCardContextInfo();
            if (cardContextInfo4 != null) {
                strLJ = cardContextInfo4.LJ();
            } else {
                strLJ = null;
            }
            c994120brr.LJIIL(strLJ);
            C994140brt cardContextInfo5 = nearbyC2DynamicCard.getCardContextInfo();
            if (cardContextInfo5 != null) {
                strLJFF = cardContextInfo5.LJFF();
            } else {
                strLJFF = null;
            }
            c994120brr.LJIILIIL(strLJFF);
        }
        Aweme aweme = nearbyC2CardData.getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c994120brr.LIZJ(authorUid);
        c994120brr.LIZLLL(i2);
        c994120brr.LJIIJ(i);
        c994120brr.LIZIZ(i3);
        if (c994120brr.LIZ() == null) {
            Aweme aweme2 = nearbyC2CardData.getAweme();
            if (aweme2 != null && (poiStruct = aweme2.getPoiStruct()) != null) {
                str = poiStruct.poiId;
            }
            c994120brr.LJII(str);
        }
        return c994120brr;
    }
}
