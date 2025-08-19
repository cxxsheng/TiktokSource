package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.NearbyCityBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976620bPd {
    public static final List<C976630bPe> LIZIZ(NearbyC2HomepageResponse nearbyC2HomepageResponse) {
        int tabId;
        Intrinsics.checkNotNullParameter(nearbyC2HomepageResponse, "<this>");
        Map<Integer, ? extends List<C976630bPe>> map = nearbyC2HomepageResponse.j;
        if (map != null) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo = nearbyC2HomepageResponse.p;
            if (nearbyC2HomepageInfo != null) {
                tabId = nearbyC2HomepageInfo.getCurrentFeedTab();
            } else {
                tabId = FeedTab.RECOMMEND.getTabId();
            }
            return map.get(Integer.valueOf(tabId));
        }
        return null;
    }

    public static final NearbyFeedItemList LIZ(NearbyC2HomepageResponse nearbyC2HomepageResponse) {
        int i;
        NearbyCityBean nearbyCityBean;
        String serverLatency;
        String deliveryInfo;
        ArrayList arrayList;
        ArrayList arrayList2;
        C978060bRx controlInfo;
        C978060bRx controlInfo2;
        Map<Integer, C976640bPf> feedShowStyleList;
        Intrinsics.checkNotNullParameter(nearbyC2HomepageResponse, "<this>");
        NearbyFeedItemList nearbyFeedItemList = new NearbyFeedItemList();
        int i2 = 0;
        nearbyFeedItemList.status_code = 0;
        NearbyC2HomepageInfo nearbyC2HomepageInfo = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo != null && nearbyC2HomepageInfo.getHasMore() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        nearbyFeedItemList.setHasMore(i);
        NearbyCities.CityBean cityBean = nearbyC2HomepageResponse.d;
        AtomicTaskConfig atomicTaskConfigLIZ = null;
        if (cityBean != null) {
            Object objLIZ = C021T.LIZ(C021S.LJIIIIZZ(cityBean), NearbyCityBean.class);
            Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
            nearbyCityBean = (NearbyCityBean) objLIZ;
        } else {
            nearbyCityBean = null;
        }
        nearbyFeedItemList.setCurrentCity(nearbyCityBean);
        nearbyFeedItemList.setExtra(nearbyC2HomepageResponse.b);
        nearbyFeedItemList.setLogPb(nearbyC2HomepageResponse.c);
        NearbyC2HomepageInfo nearbyC2HomepageInfo2 = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo2 != null) {
            serverLatency = nearbyC2HomepageInfo2.getServerLatency();
        } else {
            serverLatency = null;
        }
        nearbyFeedItemList.setServerLatency(serverLatency);
        NearbyC2HomepageInfo nearbyC2HomepageInfo3 = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo3 != null) {
            deliveryInfo = nearbyC2HomepageInfo3.getDeliveryInfo();
        } else {
            deliveryInfo = null;
        }
        nearbyFeedItemList.setDeliveryInfo(deliveryInfo);
        List<C976630bPe> listLIZIZ = LIZIZ(nearbyC2HomepageResponse);
        if (listLIZIZ != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (((C976630bPe) obj).LIZ() != null) {
                    arrayList3.add(obj);
                }
            }
            Iterator it = arrayList3.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C976630bPe c976630bPe = (C976630bPe) next;
                if (c976630bPe.LIZLLL() != null) {
                    nearbyFeedItemList.getFeedFrameAttrsList().put(i3, c976630bPe.LIZLLL());
                }
                if (c976630bPe.LJII() != null && (feedShowStyleList = nearbyFeedItemList.getFeedShowStyleList()) != null) {
                    feedShowStyleList.put(Integer.valueOf(i3), c976630bPe.LJII());
                }
                i3 = i4;
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList.add(((C976630bPe) it2.next()).LIZ());
            }
        } else {
            arrayList = null;
        }
        nearbyFeedItemList.setItems(arrayList);
        nearbyFeedItemList.setCardList(LIZIZ(nearbyC2HomepageResponse));
        List<C976630bPe> listLIZIZ2 = LIZIZ(nearbyC2HomepageResponse);
        if (listLIZIZ2 != null) {
            int i5 = 0;
            for (Object obj2 : listLIZIZ2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C976630bPe c976630bPe2 = (C976630bPe) obj2;
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ = c976630bPe2.LIZIZ();
                if (nearbyC2DynamicCardLIZIZ != null) {
                    nearbyC2DynamicCardLIZIZ.setCardIndex(i5);
                    nearbyC2DynamicCardLIZIZ.setLatestImpressionTransportInfo(c976630bPe2.LJ());
                    nearbyC2DynamicCardLIZIZ.setSubType(c976630bPe2.LJIIIZ());
                    nearbyC2DynamicCardLIZIZ.setStyle(c976630bPe2.LJIIIIZZ());
                    nearbyC2DynamicCardLIZIZ.setSchema(c976630bPe2.LJI());
                }
                Aweme awemeLIZ = c976630bPe2.LIZ();
                if (awemeLIZ != null) {
                    awemeLIZ.grouponLatestImpressionTransportInfo = c976630bPe2.LJ();
                }
                i5 = i6;
            }
        }
        List<C976630bPe> listLIZIZ3 = LIZIZ(nearbyC2HomepageResponse);
        if (listLIZIZ3 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listLIZIZ3) {
                if (((C976630bPe) obj3).LIZIZ() != null) {
                    arrayList4.add(obj3);
                }
            }
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int i7 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C976630bPe c976630bPe3 = (C976630bPe) next2;
                if (c976630bPe3.LIZLLL() != null) {
                    nearbyFeedItemList.getDynamicCardFrameAttrsList().put(i2, c976630bPe3.LIZLLL());
                }
                i2 = i7;
            }
            arrayList2 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                NearbyC2DynamicCard nearbyC2DynamicCardLIZIZ2 = ((C976630bPe) it4.next()).LIZIZ();
                if (nearbyC2DynamicCardLIZIZ2 != null) {
                    arrayList2.add(nearbyC2DynamicCardLIZIZ2);
                }
            }
        } else {
            arrayList2 = null;
        }
        nearbyFeedItemList.setDynamicCardList(arrayList2);
        NearbyC2HomepageInfo nearbyC2HomepageInfo4 = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo4 != null) {
            controlInfo = nearbyC2HomepageInfo4.getControlInfo();
        } else {
            controlInfo = null;
        }
        nearbyFeedItemList.setFeedControlInfo(controlInfo);
        NearbyC2HomepageInfo nearbyC2HomepageInfo5 = nearbyC2HomepageResponse.p;
        if (nearbyC2HomepageInfo5 != null && (controlInfo2 = nearbyC2HomepageInfo5.getControlInfo()) != null) {
            atomicTaskConfigLIZ = controlInfo2.LIZ();
        }
        nearbyFeedItemList.setAtomicTaskConfig(atomicTaskConfigLIZ);
        nearbyFeedItemList.setDiamondCardList(nearbyC2HomepageResponse.h);
        nearbyFeedItemList.setFeedTabConfig(nearbyC2HomepageResponse.i);
        return nearbyFeedItemList;
    }
}
