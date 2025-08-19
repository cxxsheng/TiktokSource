package X;

import android.os.SystemClock;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubscribeStatus;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.viewmodel.DirectPlayCGCardViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680690tjE {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Aweme LIZ;
    public long LIZIZ;
    public volatile boolean LIZJ;

    public C1680690tjE(Aweme aweme) {
        this.LIZ = aweme;
    }

    public final void LIZIZ(boolean z) {
        String aid;
        GameInfo gameInfo;
        Object obj;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.LIZIZ;
        if (j <= 0) {
            return;
        }
        long j2 = jElapsedRealtime - j;
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        Map mapLIZ = LIZ(this.LIZ, directPlayCloudGameInfoLIZIZ);
        mapLIZ.put("user_id", currentUserId);
        mapLIZ.put("enter_from", "homepage_hot");
        Set<String> set = C1675600tb1.LIZ;
        boolean zLJII = C1675600tb1.LJII(this.LIZ);
        String str = ProfileManager.VERSION;
        if (zLJII && directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null) {
            if (gameInfo.getSubscribeStatus() != SubscribeStatus.SUBSCRIBED.getValue()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            mapLIZ.put("main_is_subscribed", obj);
        }
        if (!z) {
            str = "0";
        }
        mapLIZ.put("if_success_show", str);
        mapLIZ.put("duration", String.valueOf(j2 / 1000));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_feed_tap_stand_duration", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "trackBackgroundDuration", "(Z)V", "0");
    }

    public final void LIZLLL(AbstractC1680750tjK failStruct) {
        String aid;
        GameInfo gameInfo;
        String str;
        Intrinsics.checkNotNullParameter(failStruct, "failStruct");
        String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        Map mapLIZ = LIZ(this.LIZ, directPlayCloudGameInfoLIZIZ);
        mapLIZ.put("user_id", curUserId);
        mapLIZ.put("enter_from", "homepage_hot");
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LJII(this.LIZ) && directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null) {
            if (gameInfo.getSubscribeStatus() == SubscribeStatus.SUBSCRIBED.getValue()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapLIZ.put("main_is_subscribed", str);
        }
        mapLIZ.put("fail_code", String.valueOf(failStruct.LIZ));
        mapLIZ.put("fail_reason", failStruct.LIZIZ);
        if (Intrinsics.areEqual(failStruct, C1680780tjN.LIZJ)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.LIZIZ;
            if (j > 0) {
                mapLIZ.put("scene_not_ready_duration", String.valueOf(jElapsedRealtime - j));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_feed_tap_client_show_fail", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "trackDirectPlayCardClientNotReady", "(Lcom/bytedance/android/gamecp_business_impl/service/cloudgame/feedalien/instantplay/report/DirectPlayCardFailStruct;)V", "0");
        if (Intrinsics.areEqual(failStruct, C1680790tjO.LIZJ)) {
            LIZIZ(false);
        } else {
            LJ(false);
        }
    }

    public final void LJ(boolean z) {
        String aid;
        GameInfo gameInfo;
        Object obj;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.LIZIZ;
        if (j <= 0) {
            return;
        }
        long j2 = jElapsedRealtime - j;
        if (z) {
            this.LIZIZ = jElapsedRealtime;
        }
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        Map mapLIZ = LIZ(this.LIZ, directPlayCloudGameInfoLIZIZ);
        mapLIZ.put("user_id", currentUserId);
        mapLIZ.put("enter_from", "homepage_hot");
        Set<String> set = C1675600tb1.LIZ;
        boolean zLJII = C1675600tb1.LJII(this.LIZ);
        String str = ProfileManager.VERSION;
        if (zLJII && directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null) {
            if (gameInfo.getSubscribeStatus() != SubscribeStatus.SUBSCRIBED.getValue()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            mapLIZ.put("main_is_subscribed", obj);
        }
        if (!z) {
            str = "0";
        }
        mapLIZ.put("if_success_show", str);
        mapLIZ.put("duration", String.valueOf(j2 / 1000));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_feed_tap_preload_duration", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "trackPreloadDuration", "(Z)V", "0");
    }

    public static Map LIZ(Aweme aweme, DirectPlayCloudGameInfo directPlayCloudGameInfo) {
        String promoteGameId;
        String gameId;
        String cloudGameId;
        String sceneName;
        GameInfo gameInfo;
        GameInfo gameInfo2;
        GameInfo gameInfo3;
        GameInfo gameInfo4;
        GameInfo gameInfo5;
        String str;
        String str2;
        FeedCardTemplateInfo feedCardTemplateInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String gameName = null;
        if (aweme != null) {
            Set<String> set = C1675600tb1.LIZ;
            eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
            FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
            if (feedEventCardInfo != null) {
                str = feedEventCardInfo.businessId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("business_id", str);
            FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
            if (feedEventCardInfo2 != null && (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) != null) {
                str2 = feedCardTemplateInfo.frameCardUniqueId;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("card_unique_id", str2);
        }
        if (directPlayCloudGameInfo != null && (gameInfo5 = directPlayCloudGameInfo.getGameInfo()) != null) {
            promoteGameId = gameInfo5.getPromoteGameId();
        } else {
            promoteGameId = null;
        }
        eventMapBuilderNewBuilder.appendParam("promote_game_id", promoteGameId);
        if (directPlayCloudGameInfo != null && (gameInfo4 = directPlayCloudGameInfo.getGameInfo()) != null) {
            gameId = gameInfo4.getGameId();
        } else {
            gameId = null;
        }
        eventMapBuilderNewBuilder.appendParam("cg_gameid_gp", gameId);
        if (directPlayCloudGameInfo != null && (gameInfo3 = directPlayCloudGameInfo.getGameInfo()) != null) {
            cloudGameId = gameInfo3.getCloudGameId();
        } else {
            cloudGameId = null;
        }
        eventMapBuilderNewBuilder.appendParam("cg_gameid", cloudGameId);
        if (directPlayCloudGameInfo != null && (gameInfo2 = directPlayCloudGameInfo.getGameInfo()) != null) {
            sceneName = gameInfo2.getSceneName();
        } else {
            sceneName = null;
        }
        eventMapBuilderNewBuilder.appendParam("card_name", sceneName);
        if (directPlayCloudGameInfo != null && (gameInfo = directPlayCloudGameInfo.getGameInfo()) != null) {
            gameName = gameInfo.getGameName();
        }
        eventMapBuilderNewBuilder.appendParam("game_name", gameName);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "run(...)");
        return mapBuilder;
    }

    public final void LIZJ(String str, String btnType) {
        String aid;
        AbstractC1680730tjI abstractC1680730tjILIZ;
        String str2;
        String promoteGameId;
        String gameName;
        C1680990tji<String, AbstractC1680730tjI> c1680990tji;
        String aid2;
        String str3;
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        Map mapLIZ = C1680700tjF.LIZ(this.LIZ);
        Aweme aweme = this.LIZ;
        String sceneName = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        mapLIZ.put("enter_from", str);
        mapLIZ.put("btn_type", btnType);
        if (directPlayCloudGameInfoLIZIZ != null) {
            Set<String> set = C1675600tb1.LIZ;
            if (C1675600tb1.LJII(this.LIZ)) {
                GameInfo gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo();
                if (gameInfo != null) {
                    if (gameInfo.getSubscribeStatus() == SubscribeStatus.SUBSCRIBED.getValue()) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    mapLIZ.put("main_is_subscribed", str3);
                }
                GameInfo gameInfo2 = directPlayCloudGameInfoLIZIZ.getGameInfo();
                if (gameInfo2 != null) {
                    mapLIZ.put("subscription_source", String.valueOf(gameInfo2.getSubscriptionSource()));
                }
            }
            DirectPlayCGCardViewModel directPlayCGCardViewModelLIZLLL = C1680550tj0.LIZLLL();
            if (directPlayCGCardViewModelLIZLLL != null && (c1680990tji = directPlayCGCardViewModelLIZLLL.d) != null) {
                Aweme aweme2 = this.LIZ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                abstractC1680730tjILIZ = c1680990tji.LIZ(aid2);
            } else {
                abstractC1680730tjILIZ = null;
            }
            if (!Intrinsics.areEqual(abstractC1680730tjILIZ, new C1680630tj8(false))) {
                str2 = "yes";
            } else {
                str2 = "no";
            }
            mapLIZ.put("if_time_out_tap", str2);
            GameInfo gameInfo3 = directPlayCloudGameInfoLIZIZ.getGameInfo();
            if (gameInfo3 != null) {
                promoteGameId = gameInfo3.getPromoteGameId();
            } else {
                promoteGameId = null;
            }
            mapLIZ.put("promote_game_id", promoteGameId);
            GameInfo gameInfo4 = directPlayCloudGameInfoLIZIZ.getGameInfo();
            if (gameInfo4 != null) {
                gameName = gameInfo4.getGameName();
            } else {
                gameName = null;
            }
            mapLIZ.put("game_name", gameName);
            GameInfo gameInfo5 = directPlayCloudGameInfoLIZIZ.getGameInfo();
            if (gameInfo5 != null) {
                sceneName = gameInfo5.getSceneName();
            }
            mapLIZ.put("card_name", sceneName);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_cg_feed_tap_click", (Map<String, String>) mapLIZ, "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.report.DirectPlayCGCardTracker", "trackDirectPlayCardClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
