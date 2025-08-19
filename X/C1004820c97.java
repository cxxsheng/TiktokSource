package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004820c97 {
    public static C1004000c7n LIZ;

    public static void LIZIZ() {
        LifeMallMessageStruct lifeMallMessageStruct;
        LifeMallMessageStruct lifeMallMessageStruct2;
        if (LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("清除气泡缓存: ");
            C1004000c7n c1004000c7n = LIZ;
            if (c1004000c7n != null) {
                lifeMallMessageStruct = c1004000c7n.LIZJ;
            } else {
                lifeMallMessageStruct = null;
            }
            sb.append(LIZLLL(lifeMallMessageStruct));
            String strRelease = StringBuilderCache.release(sb);
            C1004000c7n c1004000c7n2 = LIZ;
            if (c1004000c7n2 != null) {
                lifeMallMessageStruct2 = c1004000c7n2.LIZJ;
            } else {
                lifeMallMessageStruct2 = null;
            }
            LIZJ(strRelease, "清除气泡缓存", LIZLLL(lifeMallMessageStruct2));
        }
        LIZ = null;
    }

    public static boolean LJI() {
        Long lValueOf;
        LifeMallMessageStruct lifeMallMessageStruct;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1004000c7n c1004000c7n = LIZ;
        if (c1004000c7n != null && (lifeMallMessageStruct = c1004000c7n.LIZJ) != null) {
            lValueOf = Long.valueOf(lifeMallMessageStruct.getExpireTimeMs());
        } else {
            lValueOf = null;
        }
        if (jCurrentTimeMillis <= C547560LSt.LIZJ(0L, lValueOf)) {
            return true;
        }
        return false;
    }

    public static String LIZLLL(LifeMallMessageStruct lifeMallMessageStruct) {
        String str;
        NearbyBubbleStruct nearbyTabBubble;
        if (lifeMallMessageStruct != null && (nearbyTabBubble = lifeMallMessageStruct.getNearbyTabBubble()) != null) {
            str = nearbyTabBubble.nearbyTabBubbleText;
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void LJ(String poiId) {
        String poiId2;
        LifeMallMessageStruct lifeMallMessageStruct;
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        C1004000c7n c1004000c7n = LIZ;
        if (c1004000c7n != null && (lifeMallMessageStruct = c1004000c7n.LIZJ) != null) {
            poiId2 = lifeMallMessageStruct.getPoiId();
        } else {
            poiId2 = null;
        }
        if (Intrinsics.areEqual(poiId, poiId2)) {
            LIZIZ();
        }
    }

    public static void LJFF(long j) {
        Long lValueOf;
        C1004000c7n c1004000c7n;
        LifeNoticeStruct lifeNoticeStruct;
        LifeMallMessageStruct lifeMallMessageStruct;
        C1004000c7n c1004000c7n2 = LIZ;
        if (c1004000c7n2 != null && (lifeMallMessageStruct = c1004000c7n2.LIZJ) != null) {
            lValueOf = Long.valueOf(lifeMallMessageStruct.getExpireTimeS());
        } else {
            lValueOf = null;
        }
        if (C547560LSt.LIZJ(0L, lValueOf) < j && (c1004000c7n = LIZ) != null) {
            c1004000c7n.LIZJ.setExpireTimeS(j);
            try {
                C1004000c7n c1004000c7n3 = LIZ;
                if (c1004000c7n3 != null && (lifeNoticeStruct = c1004000c7n3.LIZIZ) != null) {
                    lifeNoticeStruct.setRawData(GsonUtil.getGson().toJson(c1004000c7n, LifeMallMessageStruct.class));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.byt3.ca.bub.off23", "ucaexp11ti", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "OfflineBubbleCache", O.C("parse error ", e.getMessage()));
            }
        }
    }

    public static void LIZJ(String str, String str2, String str3) {
        C2401111IsM.LIZIZ.LJJJJIZL("offline_cache_bubble_tip", str, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", str2), TuplesKt.to("bubble_text", str3)));
    }

    public static void LIZ(int i, NearbySyncData nearbySyncData, LifeMallMessageStruct lifeMallMessageStruct, LifeNoticeStruct lifeNoticeStruct) {
        LifeMallMessageStruct lifeMallMessageStruct2 = null;
        LIZ = new C1004000c7n(i, nearbySyncData, lifeMallMessageStruct, lifeNoticeStruct.copy(lifeNoticeStruct.noticeType, lifeNoticeStruct.rawData, lifeNoticeStruct.logId, lifeNoticeStruct.timeStamp, lifeNoticeStruct.bizId, lifeNoticeStruct.actionType, lifeNoticeStruct.templateType, lifeNoticeStruct.deleteCollectCardAid, lifeNoticeStruct.bubbleData, lifeNoticeStruct.linkType, lifeNoticeStruct.leaveCardAid, lifeNoticeStruct.nearbyData));
        String bubbleCacheTrigger = lifeNoticeStruct.getBubbleCacheTrigger();
        if (bubbleCacheTrigger == null || bubbleCacheTrigger.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("添加气泡缓存:");
            C1004000c7n c1004000c7n = LIZ;
            LifeMallMessageStruct lifeMallMessageStruct3 = null;
            if (c1004000c7n != null) {
                lifeMallMessageStruct2 = c1004000c7n.LIZJ;
            }
            sb.append(LIZLLL(lifeMallMessageStruct2));
            String strRelease = StringBuilderCache.release(sb);
            C1004000c7n c1004000c7n2 = LIZ;
            if (c1004000c7n2 != null) {
                lifeMallMessageStruct3 = c1004000c7n2.LIZJ;
            }
            LIZJ(strRelease, "缓存气泡", LIZLLL(lifeMallMessageStruct3));
        }
    }
}
