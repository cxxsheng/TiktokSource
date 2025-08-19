package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.presenter.SkylightRequestType;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1419, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1419 {
    public static final AnonymousClass1419 LIZ = new AnonymousClass1419();
    public static boolean LIZIZ;

    public static void LIZ(C141A c141a, List responses, List itemWrapperList) {
        SkylightRequestType skylightRequestType;
        Object next;
        boolean z;
        Integer numValueOf;
        int followingCount;
        String str;
        int followerCount;
        boolean z2;
        Object next2;
        String str2;
        int followingCount2;
        int followerCount2;
        boolean z3;
        List<? extends C141Y> list;
        Intrinsics.checkNotNullParameter(responses, "responses");
        Intrinsics.checkNotNullParameter(itemWrapperList, "itemWrapperList");
        if (c141a != null) {
            skylightRequestType = c141a.LIZJ;
        } else {
            skylightRequestType = null;
        }
        Iterator it = responses.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C141B) next).LIZ == SkyLightReq.LiveFeedApi) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C141B c141b = (C141B) next;
        if (c141b != null && c141b.LJ != null) {
            z = true;
        } else {
            z = false;
        }
        if (c141b != null && (list = c141b.LIZJ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C141Y) obj).LIZ()) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            followingCount = curUser.getFollowingCount();
        } else {
            followingCount = -1;
        }
        if (c141b != null) {
            str = c141b.LIZLLL;
        } else {
            str = null;
        }
        User curUser2 = AccountProxyService.userService().getCurUser();
        if (curUser2 != null) {
            followerCount = curUser2.getFollowerCount();
        } else {
            followerCount = -1;
        }
        int i = followingCount - followerCount;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator it2 = ((ArrayList) responses).iterator();
        while (it2.hasNext()) {
            C141B c141b2 = (C141B) it2.next();
            SkyLightReq skyLightReq = c141b2.LIZ;
            if (skyLightReq != SkyLightReq.LiveFeedApi && skyLightReq != null) {
                eventMapBuilderNewBuilder.appendParam(c141b2.LIZIZ + "_requestId", c141b2.LIZLLL);
                eventMapBuilderNewBuilder.appendParam(c141b2.LIZIZ + "_itemCount", c141b2.LIZJ.size());
                String str3 = "is_" + c141b2.LIZIZ + "_request_error";
                if (c141b2.LJ == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                eventMapBuilderNewBuilder.appendParam(str3, Boolean.valueOf(z3));
            }
        }
        eventMapBuilderNewBuilder.appendParam("is_background", Boolean.valueOf(LIZIZ));
        eventMapBuilderNewBuilder.appendParam("following_count", followingCount);
        eventMapBuilderNewBuilder.appendParam("request_type", skylightRequestType);
        Boolean bool = Boolean.FALSE;
        eventMapBuilderNewBuilder.appendParam("is_process_error", bool);
        eventMapBuilderNewBuilder.appendParam("is_live_request_error", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("is_often_watch_request_error", bool);
        eventMapBuilderNewBuilder.appendParam("is_program_request_error", bool);
        ArrayList arrayList2 = (ArrayList) itemWrapperList;
        eventMapBuilderNewBuilder.appendParam("is_all_empty", Boolean.valueOf(arrayList2.isEmpty()));
        if (numValueOf != null && numValueOf.intValue() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_live_empty", Boolean.valueOf(z2));
        eventMapBuilderNewBuilder.appendParam("is_often_watch_empty", Boolean.TRUE);
        eventMapBuilderNewBuilder.appendParam("is_request_program", bool);
        eventMapBuilderNewBuilder.appendParam("live_requestId", str);
        eventMapBuilderNewBuilder.appendParam("program_requestId", "");
        eventMapBuilderNewBuilder.appendParam("often_watch_requestId", "");
        eventMapBuilderNewBuilder.appendParam("follower_count", followerCount);
        eventMapBuilderNewBuilder.appendParam("following_and_follower_diff", i);
        Map<String, String> params = eventMapBuilderNewBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_skylight_monitor", params, "com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightMonitor", "com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightMonitor", "monitorSkyLightResponse", "(Lcom/ss/android/ugc/aweme/feed/presenter/FollowSkylightRequestModel;Ljava/util/List;Ljava/util/List;)V", "0");
        FollowSkyLightLogger followSkyLightLogger = FollowSkyLightLogger.LIZ;
        Intrinsics.checkNotNull(params);
        followSkyLightLogger.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it3 = responses.iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (((C141B) next2).LIZ == SkyLightReq.LiveFeedApi) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C141B c141b3 = (C141B) next2;
        if (c141b3 != null) {
            str2 = c141b3.LIZLLL;
        } else {
            str2 = null;
        }
        Iterator it4 = itemWrapperList.iterator();
        int i2 = 0;
        while (it4.hasNext()) {
            if (((C141Y) it4.next()).LIZ()) {
                i2++;
            }
        }
        User curUser3 = AccountProxyService.userService().getCurUser();
        if (curUser3 != null) {
            followingCount2 = curUser3.getFollowingCount();
        } else {
            followingCount2 = -1;
        }
        User curUser4 = AccountProxyService.userService().getCurUser();
        if (curUser4 != null) {
            followerCount2 = curUser4.getFollowerCount();
        } else {
            followerCount2 = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("following_count=");
        sb.append(followingCount2);
        sb.append(", follower_count=");
        sb.append(followerCount2);
        sb.append("is_cold_start=");
        sb.append(AnonymousClass1417.LJJIIJZLJL);
        sb.append(", live_requestId=");
        sb.append(str2);
        sb.append(", program_requestId=");
        sb.append("");
        sb.append(", often_watch_requestId=");
        sb.append("");
        sb.append(", item_count=");
        sb.append(Integer.valueOf(arrayList2.size()));
        sb.append(", room_count=");
        sb.append(i2);
        sb.append(", program_count=");
        sb.append(0);
        sb.append(", feedParams=");
        sb.append(c141a);
        sb.append(", params=");
        sb.append(params);
        CrashlyticsWrapper.log("follow_skylight_request_success", StringBuilderCache.release(sb));
    }
}
