package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.MobCardPicLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.struct.PicCategory;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004090c7w implements InterfaceC1006670cC6 {
    public static NearbyTabDotInfo LIZ;
    public static Aweme LIZIZ;

    @Override // X.InterfaceC1006670cC6
    public final void LJIIIZ() {
        LIZ = null;
    }

    @Override // X.InterfaceC1006670cC6
    public final void LJFF() {
    }

    public static String LIZJ(NearbyTabDotInfo nearbyTabDotInfo) {
        Integer numValueOf;
        if (nearbyTabDotInfo == null || (numValueOf = Integer.valueOf(nearbyTabDotInfo.getDotType())) == null) {
            return null;
        }
        if (numValueOf.intValue() != 2 && numValueOf.intValue() != 1) {
            return null;
        }
        return nearbyTabDotInfo.getDotText();
    }

    @Override // X.InterfaceC1006670cC6
    public final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        String strLIZJ = C1006140cBF.LIZJ();
        String city = aweme.getCity();
        if (TextUtils.equals(strLIZJ, city)) {
            return true;
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (TextUtils.isEmpty(city) && poiStruct != null) {
            city = poiStruct.getCityCode();
        }
        if (TextUtils.isEmpty(strLIZJ) || TextUtils.isEmpty(city)) {
            return false;
        }
        return TextUtils.equals(strLIZJ, city);
    }

    @Override // X.InterfaceC1006670cC6
    public final void LJIIIIZZ(long j, String str) {
        Lazy lazy = MobCardPicLoadHelper.LIZ;
        if (str != null && str.length() != 0) {
            ((LruCache) MobCardPicLoadHelper.LIZ.getValue()).put(str, Long.valueOf(j));
        }
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, NearbyTabDotInfo nearbyTabDotInfo) {
        Integer numValueOf;
        String str;
        if (nearbyTabDotInfo != null && (numValueOf = Integer.valueOf(nearbyTabDotInfo.getDotScene())) != null) {
            if (numValueOf.intValue() == 5) {
                str = "mall";
            } else if (numValueOf.intValue() != 7) {
                return;
            } else {
                str = "single_poi";
            }
            eventMapBuilder.appendParam("module_type", str);
        }
    }

    @Override // X.InterfaceC1006670cC6
    public final void LJII(String str, String str2) {
        Lazy lazy = MobCardPicLoadHelper.LIZ;
        if (StringUtilsKt.isNonNullOrEmpty(str) && StringUtilsKt.isNonNullOrEmpty(str2)) {
            Lazy lazy2 = MobCardPicLoadHelper.LIZJ;
            HashSet hashSet = (HashSet) ((LruCache) lazy2.getValue()).get(str);
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            LruCache lruCache = (LruCache) lazy2.getValue();
            Intrinsics.checkNotNull(str2);
            hashSet.add(str2);
            lruCache.put(str, hashSet);
        }
    }

    public static String LJIIL(NearbyTabDotInfo nearbyTabDotInfo, NearbyPageType pageType) {
        boolean z;
        Integer type;
        int iIntValue;
        if (nearbyTabDotInfo == null && C1003980c7l.LJIIL(pageType)) {
            return "bubble";
        }
        if (nearbyTabDotInfo != null && nearbyTabDotInfo.getDotType() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            NearbyGeneralBubbleStruct nearbyGeneralBubble = nearbyTabDotInfo.getNearbyGeneralBubble();
            if (nearbyGeneralBubble != null && (type = nearbyGeneralBubble.getType()) != null && (iIntValue = type.intValue()) != -1) {
                Keva keva = C1003980c7l.LIZ;
                Intrinsics.checkNotNullParameter(pageType, "pageType");
                C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
                if (c1003870c7aLJI != null && c1003870c7aLJI.LJFF == iIntValue) {
                    C1003870c7a c1003870c7aLJI2 = C1003980c7l.LJI(pageType);
                    if (c1003870c7aLJI2 == null || c1003870c7aLJI2.LJI != iIntValue) {
                        return "bubble";
                    }
                    return "dot_and_bubble";
                }
                return "yellow_dot";
            }
            return "yellow_dot";
        }
        if (nearbyTabDotInfo != null) {
            if (nearbyTabDotInfo.getDotType() == 2) {
                return "label_dot";
            }
            if (nearbyTabDotInfo.getDotType() == 1) {
                return "num_dot";
            }
        }
        return null;
    }

    @Override // X.InterfaceC1006670cC6
    public final String LIZLLL(Aweme aweme, TokenCert tokenCert) {
        String strLJIJ;
        if (aweme == null) {
            return "";
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
        Boolean boolLJIJI = null;
        if (iPoiMobServiceLJJIJIL != null) {
            boolLJIJI = iPoiMobServiceLJJIJIL.LJIJI();
        }
        if (Intrinsics.areEqual(boolLJIJI, Boolean.TRUE)) {
            String strLJJ = C16EO.LJJ(aweme.getDistance());
            Intrinsics.checkNotNullExpressionValue(strLJJ, "getPoiDistanceKM(...)");
            if (TextUtils.isEmpty(strLJJ) && poiStruct != null) {
                String strLJIJ2 = PoiMobServiceImpl.LJJIJIL().LJIJ(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(tokenCert), poiStruct);
                if (strLJIJ2 == null) {
                    return "";
                }
                return strLJIJ2;
            }
            return strLJJ;
        }
        if (poiStruct == null || poiStruct.poiLatitude == null || poiStruct.poiLongitude == null) {
            strLJIJ = "";
        } else {
            strLJIJ = PoiMobServiceImpl.LJJIJIL().LJIJ(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(tokenCert), poiStruct);
        }
        if (strLJIJ.length() == 0) {
            String strLJJ2 = C16EO.LJJ(aweme.getDistance());
            Intrinsics.checkNotNullExpressionValue(strLJJ2, "getPoiDistanceKM(...)");
            return strLJJ2;
        }
        return strLJIJ;
    }

    @Override // X.InterfaceC1006670cC6
    public final int[] LJIIJ(String str, String str2) {
        int i;
        int i2;
        int size;
        Integer num;
        ConcurrentHashMap concurrentHashMap;
        C1004110c7y c1004110c7y;
        Integer num2;
        Lazy lazy = MobCardPicLoadHelper.LIZ;
        int[] iArr = new int[3];
        int i3 = 0;
        if (StringUtilsKt.isNonNullOrEmpty(str) && StringUtilsKt.isNonNullOrEmpty(str2) && (concurrentHashMap = (ConcurrentHashMap) ((LruCache) MobCardPicLoadHelper.LIZIZ.getValue()).get(str)) != null && (c1004110c7y = (C1004110c7y) concurrentHashMap.get(str2)) != null && (num2 = c1004110c7y.LJI) != null && num2.intValue() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        iArr[0] = i;
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) ((LruCache) MobCardPicLoadHelper.LIZIZ.getValue()).get(str);
        if (concurrentHashMap2 != null) {
            i2 = 0;
            for (Map.Entry entry : concurrentHashMap2.entrySet()) {
                if (((C1004110c7y) entry.getValue()).LIZLLL == PicCategory.PIC_POI_HEADER && (num = ((C1004110c7y) entry.getValue()).LJI) != null && num.intValue() == 1) {
                    i2++;
                }
            }
        } else {
            i2 = 0;
        }
        iArr[1] = i2;
        HashSet hashSet = (HashSet) ((LruCache) MobCardPicLoadHelper.LIZJ.getValue()).get(str);
        if (hashSet != null) {
            size = hashSet.size();
        } else {
            size = 0;
        }
        if (size >= i2) {
            i3 = size - i2;
        }
        iArr[2] = i3;
        return iArr;
    }

    @Override // X.InterfaceC1006670cC6
    public final void LJI(boolean z, C1004110c7y mobCardPicLoadInfo, long j) {
        int i;
        Long lValueOf;
        long jLongValue;
        Intrinsics.checkNotNullParameter(mobCardPicLoadInfo, "mobCardPicLoadInfo");
        Lazy lazy = MobCardPicLoadHelper.LIZ;
        if (mobCardPicLoadInfo.LIZIZ != null && mobCardPicLoadInfo.LIZJ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            mobCardPicLoadInfo.LJI = i;
            mobCardPicLoadInfo.LJ = Long.valueOf(jCurrentTimeMillis - j);
            String str = mobCardPicLoadInfo.LIZIZ;
            if (str != null) {
                Lazy lazy2 = MobCardPicLoadHelper.LIZ;
                if (((LruCache) lazy2.getValue()).get(str) == null) {
                    jLongValue = 0;
                } else {
                    Object obj = ((LruCache) lazy2.getValue()).get(str);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    jLongValue = jCurrentTimeMillis - ((Number) obj).longValue();
                }
                lValueOf = Long.valueOf(jLongValue);
            } else {
                lValueOf = null;
            }
            mobCardPicLoadInfo.LJFF = lValueOf;
            Lazy lazy3 = MobCardPicLoadHelper.LIZIZ;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((LruCache) lazy3.getValue()).get(mobCardPicLoadInfo.LIZIZ);
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                if (!concurrentHashMap.containsKey(mobCardPicLoadInfo.LIZJ)) {
                    String str2 = mobCardPicLoadInfo.LIZJ;
                    if (str2 != null) {
                        concurrentHashMap.put(str2, mobCardPicLoadInfo);
                    }
                    MobCardPicLoadHelper.LIZ(mobCardPicLoadInfo);
                    return;
                }
                return;
            }
            LruCache lruCache = (LruCache) lazy3.getValue();
            String str3 = mobCardPicLoadInfo.LIZIZ;
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            String str4 = mobCardPicLoadInfo.LIZJ;
            if (str4 != null) {
                concurrentHashMap2.put(str4, mobCardPicLoadInfo);
            }
            lruCache.put(str3, concurrentHashMap2);
            MobCardPicLoadHelper.LIZ(mobCardPicLoadInfo);
        }
    }

    @Override // X.InterfaceC1006670cC6
    public final void LJIIJJI(boolean z, NearbyTabDotInfo nearbyTabDotInfo, NearbyPageType pageType) {
        final String str;
        String str2;
        String bubbleText;
        String bubbleTypeCategory;
        Integer numValueOf;
        boolean z2;
        String str3;
        String extraFeedTrackParam;
        String bubbleText2;
        Integer numValueOf2;
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (z) {
            LIZ = nearbyTabDotInfo;
            Keva keva = C1003980c7l.LIZ;
            C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
            if (c1003870c7aLJI != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add BubbleShowRecord ");
                if (nearbyTabDotInfo != null && (nearbyGeneralBubble = nearbyTabDotInfo.getNearbyGeneralBubble()) != null) {
                    bubbleText2 = nearbyGeneralBubble.getBubbleText();
                } else {
                    bubbleText2 = null;
                }
                sb.append(bubbleText2);
                sb.append(' ');
                if (nearbyTabDotInfo != null) {
                    numValueOf2 = Integer.valueOf(nearbyTabDotInfo.getDotType());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                StringBuilderCache.release(sb);
                c1003870c7aLJI.LJ = nearbyTabDotInfo;
            }
        }
        if (nearbyTabDotInfo == null) {
            return;
        }
        if (z) {
            str = "homepage_fresh_notice_show";
        } else {
            str = "homepage_fresh_notice_click";
        }
        InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
        int iLIZ = C1021840caZ.LIZ();
        if (!z) {
            iLIZ--;
        }
        if (nearbyTabDotInfo.getDotType() == 0) {
            str2 = "yellow_dot";
        } else if (nearbyTabDotInfo.getDotType() == 2) {
            str2 = "label_dot";
        } else if (nearbyTabDotInfo.getDotType() == 1) {
            str2 = "num_dot";
        } else {
            return;
        }
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notice_category", str2);
        eventMapBuilderNewBuilder.appendParam("label_type", LIZJ(nearbyTabDotInfo));
        eventMapBuilderNewBuilder.appendParam("dot_type", C1003980c7l.LJFF(nearbyTabDotInfo, pageType));
        eventMapBuilderNewBuilder.appendParam("dot_show_cnt", iLIZ);
        NearbyGeneralBubbleStruct nearbyGeneralBubble2 = nearbyTabDotInfo.getNearbyGeneralBubble();
        if (nearbyGeneralBubble2 != null) {
            bubbleText = nearbyGeneralBubble2.getBubbleText();
        } else {
            bubbleText = null;
        }
        eventMapBuilderNewBuilder.appendParam("bubble_type", bubbleText);
        NearbyGeneralBubbleStruct nearbyGeneralBubble3 = nearbyTabDotInfo.getNearbyGeneralBubble();
        if (nearbyGeneralBubble3 != null) {
            bubbleTypeCategory = nearbyGeneralBubble3.getBubbleTypeCategory();
        } else {
            bubbleTypeCategory = null;
        }
        eventMapBuilderNewBuilder.appendParam("bubble_type_category", bubbleTypeCategory);
        LIZIZ(eventMapBuilderNewBuilder, nearbyTabDotInfo);
        NearbyGeneralBubbleStruct nearbyGeneralBubble4 = nearbyTabDotInfo.getNearbyGeneralBubble();
        if (nearbyGeneralBubble4 != null) {
            numValueOf = Integer.valueOf(nearbyGeneralBubble4.getPageType());
        } else {
            numValueOf = null;
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(C979750bUg.LIZJ(Integer.valueOf(C547560LSt.LIZIZ(0, numValueOf))));
        if (c993790brKLJIIL != null) {
            eventMapBuilderNewBuilder.appendParam("from_group_id", c993790brKLJIIL.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("from_poi_id", c993790brKLJIIL.LIZJ);
            eventMapBuilderNewBuilder.appendParam("from_poi_backend_type", c993790brKLJIIL.LIZ);
        }
        eventMapBuilderNewBuilder.appendParam("page_type", pageType.getServerCode());
        C994330bsC.LIZ(eventMapBuilderNewBuilder, pageType);
        NearbyGeneralBubbleStruct nearbyGeneralBubble5 = nearbyTabDotInfo.getNearbyGeneralBubble();
        if (nearbyGeneralBubble5 != null && nearbyGeneralBubble5.isRebootDot()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            eventMapBuilderNewBuilder.appendParam("is_reboot_recover", 1);
        } else {
            eventMapBuilderNewBuilder.appendParam("is_reboot_recover", 0);
        }
        C1004600c8l.LIZ(eventMapBuilderNewBuilder, nearbyTabDotInfo.getNearbyGeneralBubble());
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str4 = str;
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ(str4, mapBuilder);
            }
        });
        if (z) {
            str3 = "resource_entrance_show";
        } else {
            str3 = "resource_entrance_click";
        }
        C978850bTE c978850bTE = new C978850bTE(pageType);
        NearbyGeneralBubbleStruct nearbyGeneralBubble6 = nearbyTabDotInfo.getNearbyGeneralBubble();
        if (nearbyGeneralBubble6 != null) {
            extraFeedTrackParam = nearbyGeneralBubble6.getExtraFeedTrackParam();
        } else {
            extraFeedTrackParam = null;
        }
        c978850bTE.LIZ(1, str3, extraFeedTrackParam, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0020. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0121  */
    @Override // X.InterfaceC1006670cC6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r9, java.lang.String r10, java.lang.String r11, java.lang.Integer r12, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r13) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1004090c7w.LJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, java.lang.String, java.lang.String, java.lang.Integer, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):void");
    }
}
