package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiments.LiveDupFeedShrinkOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920790Zxa {
    public static final Map<String, C920800Zxb> LIZ = new LinkedHashMap();

    public static void LIZIZ(String enterFrom, int i, long j, Aweme aweme) {
        String str;
        Date date;
        String str2;
        String idStr;
        Object authorUid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme == null || !aweme.isLive()) {
            return;
        }
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        if (i == 1) {
            str = "消重新数据";
        } else {
            str = "消重老数据";
        }
        new StringBuilder();
        Long lValueOf = Long.valueOf(j);
        if (j < 2147483647L) {
            date = new Date(1000 * j);
        } else {
            date = new Date(j);
        }
        ALogger.i("LiveRedistributeOpt__", O.C(str, "  触发消重时间戳   ", lValueOf, "    ", C207520162h.LJIIJ.format(date)));
        if (i != 1) {
            if (i != 2) {
                str2 = "";
            } else {
                str2 = "livesdk_client_impression_removal";
            }
        } else {
            str2 = "livesdk_client_duplicate_removal";
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_from_merge", enterFrom);
        pairArr[1] = TuplesKt.to("enter_method", "live_cell");
        pairArr[2] = TuplesKt.to("action_type", "click");
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null) {
            idStr = liveRoom.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[3] = TuplesKt.to("room_id", String.valueOf(idStr));
        User author = aweme.getAuthor();
        if ((author == null || (authorUid = author.getUid()) == null) && (authorUid = aweme.authorUserId) == null) {
            authorUid = aweme.getAuthorUid();
        }
        pairArr[4] = TuplesKt.to("anchor_id", String.valueOf(authorUid));
        pairArr[5] = TuplesKt.to("request_id", aweme.getRequestId());
        pairArr[6] = TuplesKt.to("time", String.valueOf(j));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.LiveRedistributeMobUtils", "com.ss.android.ugc.aweme.feed.LiveRedistributeMobUtils", "mobLiveDelete", "(ILcom/ss/android/ugc/aweme/feed/model/Aweme;JLjava/lang/String;)V", "0");
    }

    public static void LIZ(long j, String enterFrom, List list, List list2) {
        Aweme aweme;
        Long l;
        Object next;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (list != null && list2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long millis = TimeUnit.SECONDS.toMillis(j);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Aweme) it.next()).getAid());
            }
            long j2 = 0;
            if (!arrayList.isEmpty() && millis != 0) {
                Iterator it2 = list2.iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    Aweme aweme2 = (Aweme) it2.next();
                    if (aweme2.isLive() && ((l = aweme2.liveUnSelectTime) == null || l.longValue() != j2)) {
                        Long liveUnSelectTime = aweme2.liveUnSelectTime;
                        Intrinsics.checkNotNullExpressionValue(liveUnSelectTime, "liveUnSelectTime");
                        if (jCurrentTimeMillis - liveUnSelectTime.longValue() > millis && arrayList.contains(aweme2.getAid())) {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    Aweme aweme3 = (Aweme) next;
                                    if (Intrinsics.areEqual(aweme3.getAid(), aweme2.getAid()) && aweme3.isLive()) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            Aweme aweme4 = (Aweme) next;
                            if (aweme4 != null) {
                                aweme4.liveFeedFilterNoNeed = true;
                            }
                            it2.remove();
                            LIZIZ(enterFrom, 2, jCurrentTimeMillis, aweme2);
                            z = true;
                        }
                    }
                    if (((Boolean) LiveDupFeedShrinkOpt.LIZ.getValue()).booleanValue() && aweme2.isLive() && Intrinsics.areEqual(enterFrom, "homepage_hot")) {
                        C920800Zxb c920800Zxb = (C920800Zxb) ((LinkedHashMap) LIZ).get(aweme2.getAid());
                        if (c920800Zxb != null) {
                            Long liveUnSelectTime2 = aweme2.liveUnSelectTime;
                            Intrinsics.checkNotNullExpressionValue(liveUnSelectTime2, "liveUnSelectTime");
                            c920800Zxb.LIZ = liveUnSelectTime2.longValue();
                        }
                    }
                    j2 = 0;
                }
                if (z && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(list2)) != null) {
                    aweme.setDeleteWhenLoadMoreOnRecommendPage(true);
                }
            }
            if (((Boolean) LiveDupFeedShrinkOpt.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(enterFrom, "homepage_hot")) {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    Aweme aweme5 = (Aweme) it4.next();
                    C920800Zxb c920800Zxb2 = (C920800Zxb) ((LinkedHashMap) LIZ).get(aweme5.getAid());
                    if (c920800Zxb2 != null && aweme5.isLive()) {
                        long j3 = c920800Zxb2.LIZ;
                        if (j3 != 0 && jCurrentTimeMillis - j3 > millis) {
                            aweme5.liveFeedFilterNoNeed = true;
                        }
                    }
                }
            }
        }
    }
}
