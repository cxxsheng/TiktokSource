package X;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.minigame_api.merge.utils.MiniGameEventUtils;
import com.ss.android.ugc.aweme.sandbox_api.IOpenPlatformDevelopModeService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.19Ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21564919Ky {
    public static final String LIZJ(Aweme aweme) {
        String aid;
        if (aweme == null) {
            return "";
        }
        C1IUN c1iun = C1IUN.LIZJ;
        ItemMobParam itemMobParamR = c1iun.r();
        if (itemMobParamR != null && itemMobParamR.LJJIJL) {
            aid = aweme.getAid();
            if (aid == null) {
                return "";
            }
        } else {
            c1iun.r();
            if (aweme.getMixInfo() != null) {
                MixStruct mixInfo = aweme.getMixInfo();
                Intrinsics.checkNotNull(mixInfo);
                aid = mixInfo.mixId;
                if (aid == null) {
                    return "";
                }
            } else {
                aid = aweme.getAid();
                if (aid == null) {
                    return "";
                }
            }
        }
        return aid;
    }

    public static final String LIZIZ(VideoCommentPageParam videoCommentPageParam, String eventType) {
        int currentIndex;
        FeedPlayerContext feedPlayerContext;
        C1979107iM c1979107iM;
        BaseListFragmentPanel baseListFragmentPanel;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Object feedPlayerContext2 = null;
        if (videoCommentPageParam != null) {
            feedPlayerContext2 = videoCommentPageParam.getFeedPlayerContext();
        }
        if ((feedPlayerContext2 instanceof FeedPlayerContext) && (feedPlayerContext = (FeedPlayerContext) feedPlayerContext2) != null && (c1979107iM = feedPlayerContext.LIZ) != null && (baseListFragmentPanel = c1979107iM.LIZ) != null) {
            currentIndex = baseListFragmentPanel.getCurrentIndex();
        } else {
            currentIndex = -1;
        }
        if (Intrinsics.areEqual(eventType, "homepage_square") && currentIndex == 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final void LIZ(EventMapBuilder builder, Aweme aweme) {
        String logExtra;
        AnchorInfo anchorInfo;
        String logExtra2;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            HashMap map = new HashMap();
            String str = "";
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                logExtra = "";
            }
            HashMap map2 = (HashMap) GsonUtil.fromJson(logExtra, (Class) new HashMap().getClass());
            if (map2 != null) {
                map.putAll(map2);
            }
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (logExtra2 = anchorInfo.getLogExtra()) != null) {
                str = logExtra2;
            }
            HashMap map3 = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
            if (map3 != null) {
                map.putAll(map3);
            }
            if (!map.isEmpty()) {
                String json = GsonUtil.toJson(map);
                builder.appendParam("log_extra", json);
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                            builder.appendParam((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.wid.he.com94", "apanclex", "java/lang/ClassCastException", ProfileManager.VERSION);
                    C1053000dOp.LJFF("CommentHeaderWidgetV2:" + e + "  " + json);
                }
            }
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.wid.he.com94", "apanclex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C1053000dOp.LJFF("CommentHeaderWidgetV2 , parse json error " + e2);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com4.wid.he.com94", "apanclex", "java/lang/Exception", ProfileManager.VERSION);
            C1053000dOp.LJFF("CommentHeaderWidgetV2:" + e3);
        }
    }

    public static final void LIZLLL(Aweme aweme, String eventType, VideoCommentPageParam videoCommentPageParam, C19L0 commentHeaderManager) {
        String str;
        String miniGamePosition;
        String miniGameLocation;
        String miniGameLaunchFrom;
        String str2;
        String openUrl;
        String str3;
        JSONObject bdpLog;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(commentHeaderManager, "commentHeaderManager");
        MicroAppInfo microAppInfo = aweme.getMicroAppInfo();
        if (microAppInfo == null) {
            return;
        }
        String str4 = "video_page";
        if (!StringUtilsKt.isNonNullOrEmpty(eventType)) {
            str = "video_page";
        } else {
            str = eventType;
        }
        String miniGameScene = Scene.FEED_COMMENT_DETAIL;
        if (!microAppInfo.isGame()) {
            miniGamePosition = "comment_page";
            miniGameLocation = "comment_page";
            miniGameLaunchFrom = str;
        } else {
            MiniGameEventUtils miniGameEventUtils = MiniGameEventUtils.INSTANCE;
            String miniGameEnterFrom = miniGameEventUtils.getMiniGameEnterFrom(aweme, str);
            miniGamePosition = miniGameEventUtils.getMiniGamePosition(aweme, "", eventType, "comment_page");
            Intrinsics.checkNotNull(miniGameScene);
            miniGameScene = miniGameEventUtils.getMiniGameScene(aweme, miniGameScene);
            miniGameLocation = miniGameEventUtils.getMiniGameLocation(aweme, "", eventType, "comment_page");
            miniGameLaunchFrom = miniGameEventUtils.getMiniGameLaunchFrom(aweme, str);
            str = miniGameEnterFrom;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("position", miniGamePosition);
        eventMapBuilderNewBuilder.appendParam(com.bytedance.scene.Scene.SCENE_SERVICE, miniGameScene);
        eventMapBuilderNewBuilder.appendParam("launch_from", miniGameLaunchFrom);
        eventMapBuilderNewBuilder.appendParam("location", miniGameLocation);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("impr_id", aweme.getRequestId());
        eventMapBuilderNewBuilder.appendParam("mp_id", microAppInfo.getAppId());
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IOpenPlatformDevelopModeService iOpenPlatformDevelopModeService = (IOpenPlatformDevelopModeService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IOpenPlatformDevelopModeService.class));
        if (iOpenPlatformDevelopModeService != null && iOpenPlatformDevelopModeService.isSandboxMpInDevelopMode(microAppInfo.getAppId())) {
            str2 = "sandbox";
        } else if (microAppInfo.isApp()) {
            str2 = "micro_app";
        } else {
            str2 = "micro_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str2);
        eventMapBuilderNewBuilder.appendParam("mp_name", microAppInfo.getName());
        eventMapBuilderNewBuilder.appendParam("entrance_form", UGCMonitor.TYPE_VIDEO);
        if (StringUtilsKt.isNonNullOrEmpty(eventType)) {
            str4 = eventType;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str4);
        eventMapBuilderNewBuilder.appendParam("enter_position", "comment_page");
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) MiniGameEventUtils.INSTANCE.getMiniGameAdParams(aweme));
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, aweme);
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_outer", LIZIZ(videoCommentPageParam, eventType));
        SchemaInfo.Companion companion = SchemaInfo.Companion;
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            openUrl = anchorInfo.getOpenUrl();
        } else {
            openUrl = null;
        }
        SchemaInfo schemaInfo = companion.parse(openUrl);
        if (schemaInfo != null && (bdpLog = schemaInfo.getBdpLog()) != null) {
            if (bdpLog.has("comm_task_source")) {
                eventMapBuilderNewBuilder.appendParam("comm_task_source", bdpLog.opt("comm_task_source"));
            }
            if (bdpLog.has("comm_task_id")) {
                eventMapBuilderNewBuilder.appendParam("comm_task_id", bdpLog.opt("comm_task_id"));
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1IUN c1iun = C1IUN.LIZJ;
        String strE = c1iun.E();
        if (strE != null) {
            linkedHashMap.put("search_keyword", strE);
        }
        linkedHashMap.put("search_result_id", LIZJ(aweme));
        ItemMobParam itemMobParamR = c1iun.r();
        if (itemMobParamR == null || (str3 = itemMobParamR.LJIIL) == null) {
            str3 = "";
        }
        linkedHashMap.put("search_id", str3);
        for (String str5 : linkedHashMap.keySet()) {
            String str6 = (String) linkedHashMap.get(str5);
            if (str6 == null) {
                str6 = "";
            }
            eventMapBuilderNewBuilder.appendParam(str5, str6);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.widgets.header.CommentHeaderWidgetKt", "com.ss.android.ugc.aweme.comment.widgets.header.CommentHeaderWidgetKt", "reportMpShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Lcom/ss/android/ugc/aweme/comment/services/ICommentHeaderManager;Landroid/content/Context;)V", ProfileManager.VERSION);
        if (C1975207hj.LIZ(aweme)) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("anchor", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
            c19818112ZcLJ.LIZLLL("feed_anchor_mp", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
    }
}
