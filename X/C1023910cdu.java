package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0cdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023910cdu {
    public static int LIZ;
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();

    public static String LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return "click_bottom_icon";
            }
            if (num.intValue() == 2) {
                return "click_top_icon";
            }
            if (num.intValue() == 3) {
                return "slide_down";
            }
            if (num.intValue() == 7) {
                return "launch";
            }
            if (num.intValue() == 8) {
                return "slide_right";
            }
            if (num.intValue() == 10) {
                return "yellow_button";
            }
            if (num.intValue() == 11) {
                return "overtime_refresh";
            }
            if (num.intValue() == 12) {
                return "click_publish_push";
            }
            return null;
        }
        return null;
    }

    public static void LIZLLL(Integer num) {
        String str;
        LIZ++;
        LIZIZ.put("homepage_familiar", Long.valueOf(SystemClock.elapsedRealtime()));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("feed_tab", "homepage_familiar");
        if (num != null && num.intValue() == 1) {
            str = "refresh";
        } else {
            str = "load_more";
        }
        eventMapBuilderNewBuilder.appendParam("request_method", str);
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "mobFeedRequest", "(Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void LJFF(Aweme aweme, Integer num) {
        String strLIZ;
        if (num != null) {
            num.intValue();
            if (aweme != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
                eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            strLIZ = LIZ(Integer.valueOf(iIntValue));
                        } else {
                            strLIZ = "slide";
                        }
                    } else {
                        strLIZ = "click_familiar_tab";
                    }
                } else {
                    strLIZ = "click_bottom_icon";
                }
                eventMapBuilderNewBuilder.appendParam("refresh_method", strLIZ);
                eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_familiar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "mobRefreshFamiliarFeed", "(Ljava/lang/Integer;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
        }
    }

    public static void LJ(Integer num, Integer num2) {
        long jElapsedRealtime;
        String str;
        Long l = (Long) ((LinkedHashMap) LIZIZ).get("homepage_familiar");
        if (l != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
        } else {
            jElapsedRealtime = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("feed_tab", "homepage_familiar");
        if (num != null && num.intValue() == 1) {
            str = "refresh";
        } else {
            str = "load_more";
        }
        eventMapBuilderNewBuilder.appendParam("request_method", str);
        eventMapBuilderNewBuilder.appendParam("is_success", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(jElapsedRealtime));
        eventMapBuilderNewBuilder.appendParam("aweme_count", num2);
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_request_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "mobFeedResponse", "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/Integer;)V", "0");
    }

    public static void LIZIZ(String str, boolean z, boolean z2) {
        if (str != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
            eventMapBuilderNewBuilder.appendParam("refresh_method", str);
            eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("no_more_content", !z2 ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("item_forecast", "");
            eventMapBuilderNewBuilder.appendParam("is_unfollow_refresh", 0);
            eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("page_refresh_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "mobFamiliarFeedLoadMoreRequest", "(Ljava/lang/String;ZZ)V", "0");
        }
    }

    public static void LIZJ(Integer num, LogPbBean logPbBean, Exception exc) {
        long jElapsedRealtime;
        String str;
        String imprId;
        Integer numValueOf;
        ApiException apiException;
        Long l = (Long) ((LinkedHashMap) LIZIZ).get("homepage_familiar");
        if (l != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
        } else {
            jElapsedRealtime = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (LIZ == 1) {
            str = "first_refresh";
        } else if (num != null && num.intValue() == 1) {
            str = "refresh";
        } else {
            str = "load_more";
        }
        eventMapBuilderNewBuilder.appendParam("request_method", str);
        eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(jElapsedRealtime));
        String message = null;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_id", imprId);
        boolean z = exc instanceof ApiException;
        if (z && (apiException = (ApiException) exc) != null) {
            numValueOf = Integer.valueOf(apiException.getErrorCode());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("err_code", numValueOf);
        if (z && exc != null) {
            message = exc.getMessage();
        }
        eventMapBuilderNewBuilder.appendParam("error_desc", message);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_feed_request_response_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedStatistics", "mobFeedFailResponse", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/ss/android/ugc/aweme/feed/model/LogPbBean;Ljava/lang/Exception;)V", "0");
    }
}
