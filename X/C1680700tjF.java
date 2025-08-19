package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680700tjF {
    public static GameInfo LIZIZ(Aweme aweme) {
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        DirectPlayCloudGameInfo directPlayCloudGameInfo;
        if (aweme != null) {
            try {
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null && (directPlayCloudGameInfo = (DirectPlayCloudGameInfo) GsonUtil.fromJson(str, DirectPlayCloudGameInfo.class)) != null) {
                    return directPlayCloudGameInfo.getGameInfo();
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir6", "getGameInfoBeforePreload$gamecp_business_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
                C1EWE.LIZIZ(6, "DirectPlayCGCardTracker", "gameInfo fetch error, e: " + th);
                return null;
            }
        }
        return null;
    }

    public static Map LIZ(Aweme aweme) {
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        String str;
        String imprId;
        String str2;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedEventCardInfo feedEventCardInfo2;
        LogPbBean logPbBean;
        FeedEventCardInfo feedEventCardInfo3;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        String str3;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        String str4 = null;
        if (aweme != null && (feedEventCardInfo4 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo3 = feedEventCardInfo4.feedCardTemplate) != null) {
            feedCardEventTrackInfo = feedCardTemplateInfo3.eventTrack;
        } else {
            feedCardEventTrackInfo = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (feedCardEventTrackInfo != null && (str3 = feedCardEventTrackInfo.businessInfo) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str3);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.rep1.dir6", "acomfecarpar", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo3.feedCardTemplate) != null) {
            str = feedCardTemplateInfo2.frameCardUniqueId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("card_unique_id", str);
        if (aweme != null && (logPbBean = aweme.logPb) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
        eventMapBuilderNewBuilder.appendParam("is_pitaya", 0);
        if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null) {
            str2 = feedEventCardInfo2.businessId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("business_id", str2);
        Set<String> set = C1675600tb1.LIZ;
        eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
            str4 = feedCardTemplateInfo.containerType;
        }
        eventMapBuilderNewBuilder.appendParam("main_container_type", str4);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "run(...)");
        return mapBuilder;
    }

    public static void LIZJ(Aweme aweme, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Map mapLIZ = LIZ(aweme);
        mapLIZ.put("user_id", HostProxy.getHostService().getUserService().user().getCurrentUserId());
        mapLIZ.put("intercept_reason", reason);
        GameInfo gameInfoLIZIZ = LIZIZ(aweme);
        if (gameInfoLIZIZ != null) {
            mapLIZ.put("game_name", gameInfoLIZIZ.getGameName());
            mapLIZ.put("card_name", gameInfoLIZIZ.getSceneName());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_client_feed_tap_frequency_intercept", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker$Companion", "trackOnCardControl", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}
