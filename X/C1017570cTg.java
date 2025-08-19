package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager;
import com.ss.android.ugc.network.observer.NetworkState;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017570cTg {
    public static void LIZ(FetchFeedDetectorManager.FeedNullNetNotifyUIHelper.ActionType actionType, NetworkState networkState, HashMap map) {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (networkState != null && map != null) {
            try {
                HashMap map2 = (HashMap) map.get("extra_info");
                if (map2 != null) {
                    Object obj = map2.get("start_time");
                    if (obj != null && (obj instanceof Long)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jLongValue = jCurrentTimeMillis - ((Number) obj).longValue();
                        int i = C1017560cTf.LIZ[actionType.ordinal()];
                        int i2 = 2;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                str = "S";
                            } else {
                                str = "B";
                            }
                        } else {
                            str = "T";
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("start_time", obj);
                        linkedHashMap.put("show_notice_time", Long.valueOf(jCurrentTimeMillis));
                        linkedHashMap.put("notice_time", Long.valueOf(jLongValue));
                        int i3 = C1017560cTf.LIZIZ[networkState.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    i2 = -1;
                                }
                            } else {
                                i2 = 1;
                            }
                        } else {
                            i2 = 0;
                        }
                        linkedHashMap.put("detect_res", Integer.valueOf(i2));
                        HashMap map3 = new HashMap();
                        map3.put("extra_info", linkedHashMap);
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        eventMapBuilder.appendParam("network_status", str);
                        eventMapBuilder.appendParam("network_status_detail", map3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("network_observe_report", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager", "com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$Companion", "onEventV3", "(Lcom/ss/android/ugc/aweme/feed/netdetector/fetchfeed/FetchFeedDetectorManager$FeedNullNetNotifyUIHelper$ActionType;Lcom/ss/android/ugc/network/observer/NetworkState;Ljava/util/HashMap;)V", "0");
                    }
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.fet2.fet28", "oev3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }
}
