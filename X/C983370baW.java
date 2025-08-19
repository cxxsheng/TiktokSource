package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.LifeMallFeedInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0baW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983370baW {
    public static final NearbyC2CardData LIZ(C976630bPe c976630bPe, Integer num, boolean z) {
        boolean z2;
        String cardId;
        String cardId2;
        long j;
        Integer numValueOf;
        boolean absoluteIndex;
        Object objLIZJ;
        int iDoubleValue;
        String roomId;
        Intrinsics.checkNotNullParameter(c976630bPe, "<this>");
        NearbyC2CardData nearbyC2CardData = new NearbyC2CardData();
        Aweme awemeLIZ = c976630bPe.LIZ();
        boolean z3 = true;
        if (awemeLIZ != null && !awemeLIZ.isVS()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String latestImpressionTransportInfo = null;
        if (z2) {
            nearbyC2CardData.setAweme(c976630bPe.LIZ());
            Aweme awemeLIZ2 = c976630bPe.LIZ();
            if (awemeLIZ2 != null) {
                latestImpressionTransportInfo = awemeLIZ2.grouponLatestImpressionTransportInfo;
            }
            nearbyC2CardData.setLatestImpressionTransportInfo(latestImpressionTransportInfo);
        } else {
            NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ = c976630bPe.LIZIZ();
            if (nearbyC2DynamicCardLIZIZ != null && (cardId = nearbyC2DynamicCardLIZIZ.getCardId()) != null && cardId.length() != 0) {
                Aweme aweme = new Aweme();
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ2 = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ2 != null) {
                    cardId2 = nearbyC2DynamicCardLIZIZ2.getCardId();
                } else {
                    cardId2 = null;
                }
                aweme.setAid(cardId2);
                Room room = new Room();
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ3 = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ3 != null && (roomId = nearbyC2DynamicCardLIZIZ3.getRoomId()) != null) {
                    j = Long.parseLong(roomId);
                } else {
                    j = 0;
                }
                room.setId(j);
                aweme.setLiveRoom(room);
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ4 = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ4 != null) {
                    numValueOf = Integer.valueOf(nearbyC2DynamicCardLIZIZ4.getCardIndex());
                } else {
                    numValueOf = null;
                }
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ5 = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ5 != null) {
                    absoluteIndex = nearbyC2DynamicCardLIZIZ5.getAbsoluteIndex();
                } else {
                    absoluteIndex = false;
                }
                aweme.lifeMallFeedInfo = new LifeMallFeedInfo(numValueOf, absoluteIndex);
                nearbyC2CardData.setAweme(aweme);
                nearbyC2CardData.setNearbyC2DynamicCard(c976630bPe.LIZIZ());
                NearbyC2DynamicCard nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard != null) {
                    nearbyC2DynamicCard.setSchema(c976630bPe.LJI());
                }
                NearbyC2DynamicCard nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard2 != null) {
                    C1910480zhr c1910480zhrLJIIIIZZ = c976630bPe.LJIIIIZZ();
                    if (c1910480zhrLJIIIIZZ != null) {
                        objLIZJ = c1910480zhrLJIIIIZZ.LIZJ();
                    } else {
                        objLIZJ = null;
                    }
                    Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(objLIZJ));
                    if (doubleOrNull != null) {
                        iDoubleValue = (int) doubleOrNull.doubleValue();
                    } else {
                        iDoubleValue = 0;
                    }
                    nearbyC2DynamicCard2.setPredictHeight(iDoubleValue);
                }
                NearbyC2DynamicCard nearbyC2DynamicCard3 = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard3 != null) {
                    nearbyC2DynamicCard3.setSubType(c976630bPe.LJIIIZ());
                }
                NearbyC2DynamicCard nearbyC2DynamicCard4 = nearbyC2CardData.getNearbyC2DynamicCard();
                if (nearbyC2DynamicCard4 != null) {
                    nearbyC2DynamicCard4.setStyle(c976630bPe.LJIIIIZZ());
                }
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ6 = c976630bPe.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ6 != null) {
                    latestImpressionTransportInfo = nearbyC2DynamicCardLIZIZ6.getLatestImpressionTransportInfo();
                }
                nearbyC2CardData.setLatestImpressionTransportInfo(latestImpressionTransportInfo);
            } else {
                DiamondGuideTipVO diamondGuideTipVOLJFF = c976630bPe.LJFF();
                if (diamondGuideTipVOLJFF == null || diamondGuideTipVOLJFF.getContent() == null) {
                    return null;
                }
                nearbyC2CardData.setDiamondGuideTipVO(c976630bPe.LJFF());
            }
        }
        nearbyC2CardData.setCardFrameAttr(c976630bPe.LIZLLL());
        if (num == null || num.intValue() != 0 || z) {
            z3 = false;
        }
        nearbyC2CardData.setFirstPull(z3);
        nearbyC2CardData.setCardSubType(c976630bPe.LJIIIZ());
        nearbyC2CardData.setCardStyle(c976630bPe.LJIIIIZZ());
        nearbyC2CardData.setShowStyle(c976630bPe.LJII());
        nearbyC2CardData.setFeedCardUpdateReq(c976630bPe.LIZJ());
        return nearbyC2CardData;
    }
}
