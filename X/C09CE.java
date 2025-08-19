package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModuleKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.db.AlbumExtDao;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09CE, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CE {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJFF(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "" : "clean_mode" : "title_only" : "broadcast_control";
    }

    public static String LJI(int i) {
        return i != -4 ? i != -3 ? i != -2 ? i != -1 ? "" : "click_close" : "click_outside" : "slide" : "landscape_mode_slide_video";
    }

    public static String LJII(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "" : "click" : "live_end" : "dislike" : "click" : "auto" : "slide";
    }

    public static String LJIIIIZZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return UGCMonitor.EVENT_COMMENT;
            }
            if (num.intValue() == 2) {
                return "personal_page";
            }
            if (num.intValue() == 3) {
                return "compilation";
            }
            if (num.intValue() == 5) {
                return "co_author";
            }
            if (num.intValue() == 4) {
                return "co_publish_panel";
            }
            if (num.intValue() == 6) {
                return "related_video_page";
            }
            if (num.intValue() == 8) {
                return "long_video_plus";
            }
            return null;
        }
        return null;
    }

    public static void LJIILLIIL(C09CF params) {
        String authorUid;
        String mixId;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(params.LIZ);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String aid = null;
        if (awemeById != null) {
            authorUid = awemeById.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (awemeById != null) {
            aid = awemeById.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("close_method", LJI(params.LIZLLL));
        eventMapBuilderNewBuilder.appendParam("duration", params.LJ);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(awemeById)));
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", params.LIZIZ ? 1 : 0);
        String str = "";
        if (awemeById == null || (mixId = awemeById.getMixId()) == null) {
            mixId = "";
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", mixId);
        if (awemeById != null && (mixInfo = awemeById.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str = string;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_order", str);
        eventMapBuilderNewBuilder.appendParam("cmt_show_cnt_lv_1", params.LJFF);
        eventMapBuilderNewBuilder.appendParam("cmt_show_cnt_lv_2", params.LJI);
        eventMapBuilderNewBuilder.appendParam("service_id", "0");
        String lowerCase = "LANDSCAPE".toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        eventMapBuilderNewBuilder.appendParam("scene_id", lowerCase);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_comment", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logCloseComment", "(Lcom/ss/android/ugc/aweme/longervideo/landscape/mob/CloseCommentParams;)V", "0");
    }

    public static EventMapBuilder LJIIIZ(Aweme aweme, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        return eventMapBuilderNewBuilder;
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        List<CoCreatorStruct> list;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (!CoCreatorUtils.LJ(aweme)) {
            eventMapBuilder.appendParam("is_co_publish", 0);
            return;
        }
        eventMapBuilder.appendParam("is_co_publish", 1);
        CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
        if (cooperationInfoStruct == null || (list = cooperationInfoStruct.coCreators) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CoCreatorStruct) obj).inviteStatus == 1) {
                arrayList.add(obj);
            }
        }
        eventMapBuilder.appendParam("co_publish_author_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(422), 30, null));
    }

    public static void LIZLLL(EventMapBuilder eventMapBuilder, Aweme aweme) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (C1693080u3D.LJIIJJI(aweme)) {
            eventMapBuilder.appendParam("skip_status", AlbumExtDao.LIZLLL(C1695730u7U.LJIIZILJ(aweme)));
            Iterator<T> it = C2310908um.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C09CK) next).LIZ, "long_video_play_skip")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C09CK c09ck = (C09CK) next;
            if (c09ck != null && c09ck.LIZIZ == 0) {
                str = "on_video_left";
            } else {
                str = "landscape_panel";
            }
            eventMapBuilder.appendParam("skip_set_source", str);
        }
    }

    public static void LJJIFFI(Aweme aweme, String str) {
        String str2;
        String authorUid;
        String aid;
        MixStruct mixInfo;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
            str2 = mixInfo.mixId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", str2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, aweme, null, 2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_compilation_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logMixIconShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        String str2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (iDanmakuServiceLIZ.v0(aweme)) {
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            InterfaceC831630Wd4 interfaceC831630Wd4B0 = iDanmakuServiceLIZ2.b0((String) LandscapeDanmakuModuleKt.LIZ.getValue());
            if (interfaceC831630Wd4B0 != null && interfaceC831630Wd4B0.LJFF(aweme.getAid())) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            eventMapBuilder.appendParam("danmaku_switch_status", str2);
        }
    }

    public static void LIZJ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (C1693080u3D.LJIIJJI(aweme)) {
            eventMapBuilder.appendParam("insert_task_id", aweme.libfinsertTaskId);
            String str2 = aweme.boostHistoryId;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilder.appendParam("boost_task_id", str2);
            String authorUid = aweme.getAuthorUid();
            if (authorUid != null) {
                str3 = authorUid;
            }
            eventMapBuilder.appendParam("author_id", str3);
            eventMapBuilder.appendParam("recommend_type", C2378709Dq.LIZ(aweme));
            Map<String, String> mapLJII = C1697090u9g.LJII(str, "appendFormatLVideoParam", null, aweme, null, Boolean.FALSE);
            if (mapLJII != null) {
                eventMapBuilder.appendParam(mapLJII);
            }
        }
    }

    public static void LJIJI(LandscapeFeedItem landscapeFeedItem, String str, String str2) {
        Aweme aweme;
        String aid;
        String authorUid;
        String str3;
        Integer numValueOf;
        String string;
        RoomFeedCellStruct roomFeedCellStruct;
        IRoom room;
        String string2 = null;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (aweme == null || (!aweme.isLive() ? (authorUid = aweme.getAuthorUid()) == null : !((roomFeedCellStruct = aweme.getRoomFeedCellStruct()) != null && (room = roomFeedCellStruct.getRoom()) != null && (authorUid = room.getOwnerUserIdString()) != null))) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        if (aweme != null && aweme.isLive()) {
            str3 = "live";
        } else {
            str3 = UGCMonitor.TYPE_VIDEO;
        }
        eventMapBuilder.appendParam("last_view_format", str3);
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("exit_method", str2);
        if (landscapeFeedItem != null) {
            numValueOf = Integer.valueOf(C2315108vS.LIZJ(Boolean.valueOf(landscapeFeedItem.isFirst())));
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("is_landscape_first", numValueOf);
        Integer num = C23668099b.LIZJ;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilder.appendParamIfNotNull("rotate_angle_xy", string);
        Integer num2 = C23668099b.LJ;
        if (num2 != null) {
            string2 = num2.toString();
        }
        eventMapBuilder.appendParamIfNotNull("rotate_angle_z", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_exit", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logExitLandscapeMode", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/longervideo/landscape/model/LandscapeFeedItem;Ljava/lang/String;)V", "0");
    }

    public static void LJJI(Aweme aweme, String str, boolean z) {
        String str2;
        String authorUid;
        String aid;
        MixStruct mixInfo;
        MixStruct mixInfo2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        MixStruct mixInfo3 = null;
        if (aweme != null && (mixInfo2 = aweme.getMixInfo()) != null) {
            str2 = mixInfo2.mixId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", str2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        int i = 1;
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilderNewBuilder.appendParam("is_pause_mode", C2315108vS.LIZJ(Boolean.valueOf(z)));
        eventMapBuilderNewBuilder.appendParam("compilation_order", C1694890u68.LJFF(aweme));
        MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, aweme, null, 2);
        if (aweme == null || (mixInfo = aweme.getMixInfo()) == null || !C1699130uCy.LJFF(mixInfo)) {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_contain_vipvideo", i);
        if (aweme != null) {
            mixInfo3 = aweme.getMixInfo();
        }
        eventMapBuilderNewBuilder.appendParam("is_playlet_compilation", C1699130uCy.LJIJ(mixInfo3) ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Map<String, String> mapLJII = C1697090u9g.LJII(str, "compilation_bar_click", MapsKt__MapsKt.emptyMap(), aweme, null, Boolean.FALSE);
        if (mapLJII != null) {
            mapBuilder.putAll(mapLJII);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_bar_click", mapBuilder, "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logMixIconClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIJJLI(Aweme aweme, String str, boolean z, boolean z2) {
        String str2;
        if (z) {
            str2 = "change_volume_click";
        } else {
            str2 = "change_brightness_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", z2 ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLandscapePhysicalClick", "(ZLcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIILIIL(Aweme aweme, boolean z, String str, HashMap map) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilder.appendParam("is_landscape_first", z ? 1 : 0);
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logClickMoreButton", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIIZILJ(Aweme aweme, String str, boolean z, String str2) {
        String aid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", str2);
        eventMapBuilder.appendParam("is_landscape_first", C2315108vS.LIZJ(Boolean.valueOf(z)));
        eventMapBuilder.appendParam("is_landscape_status", 1);
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotzone_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logControlShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJJII(Aweme aweme, String str, boolean z, boolean z2) {
        String authorUid;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        String str3 = "on";
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("phone_rotate_status", str2);
        eventMapBuilderNewBuilder.appendParam("set_method", "landscape_setting");
        if (!z2) {
            str3 = "off";
        }
        eventMapBuilderNewBuilder.appendParam("app_rotate_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rotate_landscape_screen_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logRotateSetting", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZZ)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.Boolean r5, java.lang.Boolean r6, androidx.fragment.app.Fragment r7, java.util.HashMap r8) {
        /*
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService r0 = com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl.LJFF()
            boolean r0 = r0.LIZJ()
            r4 = 0
            if (r0 != 0) goto L26
            boolean r0 = X.C1671290tU4.LJIILJJIL()
            if (r0 != 0) goto L26
            java.lang.Class<com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService> r0 = com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService.class
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r4)
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService r0 = (com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService) r0
        L20:
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L2d
        L26:
            boolean r0 = X.C1671290tU4.LJIIIZ(r7)
            if (r0 != 0) goto L2d
            r4 = 1
        L2d:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            java.lang.String r0 = "0"
            java.lang.String r1 = "is_background_mode"
            if (r2 != 0) goto L3d
            r8.put(r1, r0)
        L3c:
            return
        L3d:
            if (r4 == 0) goto L8b
            java.lang.String r0 = "1"
            r8.put(r1, r0)
            boolean r0 = X.C1671290tU4.LJIIJJI()
            if (r0 == 0) goto L75
            java.lang.String r1 = "all_background_play_off"
        L4c:
            java.lang.String r0 = "background_type"
            r8.put(r0, r1)
            boolean r0 = X.C1671290tU4.LIZ()
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode r0 = com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper.LIZIZ()
            java.lang.String r1 = r0.getMob()
        L5f:
            java.lang.String r0 = "play_mode"
            r8.put(r0, r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
            java.lang.String r1 = "enter_method"
            if (r0 == 0) goto L78
            java.lang.String r0 = "auto"
            r8.put(r1, r0)
            return
        L72:
            java.lang.String r1 = ""
            goto L5f
        L75:
            java.lang.String r1 = "background_play"
            goto L4c
        L78:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L3c
            java.lang.String r0 = "click"
            r8.put(r1, r0)
            return
        L86:
            com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgConnectionServiceImpl r0 = com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgConnectionServiceImpl.LJ()
            goto L20
        L8b:
            r8.put(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09CE.LJ(java.lang.Boolean, java.lang.Boolean, androidx.fragment.app.Fragment, java.util.HashMap):void");
    }

    public static void LJIIL(Aweme aweme, LandscapeFeedItem landscapeFeedItem, String str, HashMap map) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        if (landscapeFeedItem != null) {
            boolValueOf = Boolean.valueOf(landscapeFeedItem.isFirst());
        } else {
            boolValueOf = null;
        }
        eventMapBuilder.appendParam("is_landscape_first", C2315108vS.LIZJ(boolValueOf));
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_panel_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logClickMorPaneleButton", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/longervideo/landscape/model/LandscapeFeedItem;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJIIJZLJL(int i, Aweme aweme, String str, String actionType, boolean z) {
        String authorUid;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilderNewBuilder.appendParam("fold_row", i);
        eventMapBuilderNewBuilder.appendParam("is_title_fold", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logVideoTitleClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;IZ)V", "0");
    }

    public static void LJIIJJI(String str, String str2, String str3, HashMap map, boolean z) {
        String authorUid;
        String aid;
        String str4;
        String mixId;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        String string;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (awemeById != null) {
            authorUid = awemeById.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (awemeById != null) {
            aid = awemeById.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(awemeById)));
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", str4);
        String str5 = "";
        if (awemeById == null || (mixId = awemeById.getMixId()) == null) {
            mixId = "";
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", mixId);
        if (awemeById != null && (mixInfo = awemeById.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str5 = string;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_order", str5);
        eventMapBuilderNewBuilder.appendParam(C1694610u5g.LIZIZ.LJIILL(awemeById));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        if (awemeById != null && C1693080u3D.LJIIJJI(awemeById)) {
            ILongVideoPlusService.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, awemeById, str2));
        }
        if (Intrinsics.areEqual(str2, "homepage_mediumvideo")) {
            eventMapBuilderNewBuilder.appendParam("is_first_video", Boolean.valueOf(z));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logClickCommentButton", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Z)V", "0");
    }

    public static void LJIL(Aweme aweme, boolean z, String str, String lockType, HashMap map) {
        Integer numValueOf;
        String aid;
        Intrinsics.checkNotNullParameter(lockType, "lockType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String authorUid = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("lock_type", lockType);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lock_screen_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLockBtnClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJ(Aweme aweme, boolean z, String str, String lockType, HashMap map) {
        Integer numValueOf;
        String aid;
        Intrinsics.checkNotNullParameter(lockType, "lockType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String authorUid = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("lock_type", lockType);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lock_screen_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLockBtnShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJIIJ(Aweme aweme, LandscapeFeedItem landscapeFeedItem, String str, String str2, HashMap map) {
        Boolean boolValueOf;
        String str3;
        MixStatisStruct mixStatisStruct;
        String string;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("group_id", C1695730u7U.LJJI(aweme));
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilder.appendParam("is_landscape_status", 1);
        if (landscapeFeedItem != null) {
            boolValueOf = Boolean.valueOf(landscapeFeedItem.isFirst());
        } else {
            boolValueOf = null;
        }
        eventMapBuilder.appendParam("is_landscape_first", C2315108vS.LIZJ(boolValueOf));
        String mixId = aweme.getMixId();
        String str4 = "";
        if (mixId == null) {
            mixId = "";
        }
        eventMapBuilder.appendParam("compilation_id", mixId);
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str4 = string;
        }
        eventMapBuilder.appendParam("compilation_order", str4);
        eventMapBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilder.appendParam("enter_method", str2);
        boolean zIsAppBackground = AppMonitor.INSTANCE.isAppBackground();
        String str5 = ProfileManager.VERSION;
        if (!zIsAppBackground) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_background_mode", str3);
        if (!KeepBgPlayServiceImpl.LJFF().LIZJ()) {
            str5 = "0";
        }
        eventMapBuilder.appendParam("background_mode_on", str5);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_pause", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logVideoPause", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/longervideo/landscape/model/LandscapeFeedItem;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIJ(Aweme aweme, String toUserId, String str, String str2, boolean z, boolean z2, HashMap map) {
        int followStatus;
        MixStatisStruct mixStatisStruct;
        String string;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("enter_method", "click_head");
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("to_user_id", toUserId);
        User author = aweme.getAuthor();
        if (author != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilder.appendParam("relation_tag", followStatus);
        eventMapBuilder.appendParam("search_id", str2);
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZ(aweme) ? 1 : 0);
        eventMapBuilder.appendParam("g_duration", C16EO.LJ(aweme));
        eventMapBuilder.appendParam("is_landscape_first", z2 ? 1 : 0);
        eventMapBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        String mixId = aweme.getMixId();
        String str3 = "";
        if (mixId == null) {
            mixId = "";
        }
        eventMapBuilder.appendParam("compilation_id", mixId);
        eventMapBuilder.appendParam(C1694610u5g.LIZIZ.LJIILL(aweme));
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str3 = string;
        }
        eventMapBuilder.appendParam("compilation_order", str3);
        if (Intrinsics.areEqual(str, "homepage_mediumvideo_landscape_mode")) {
            eventMapBuilder.appendParam(MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo_detail"));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logEnterPersonalDetail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZLjava/util/HashMap;)V", "0");
    }

    public static void LJIJJ(long j, Aweme aweme, String str, String str2, String str3, String str4, boolean z) {
        String authorUid;
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", i);
        eventMapBuilderNewBuilder.appendParam("fitscreen_status", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("ancestor_enter_from", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logFitScreenTimeBaseParam", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;)V", "0");
    }

    public static void LJJIII(long j, String str, int i, String str2, String str3, String str4, String str5) {
        String authorUid;
        String aid;
        String mixId;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        String string;
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (awemeById != null) {
            authorUid = awemeById.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (awemeById != null) {
            aid = awemeById.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParamIfNotNull("split_type", LJIIIIZZ(Integer.valueOf(i)));
        eventMapBuilderNewBuilder.appendParamIfNotNull("feed_author_id", str4);
        eventMapBuilderNewBuilder.appendParamIfNotNull("feed_group_id", str3);
        eventMapBuilderNewBuilder.appendParamIfNotNull("compilation_play_scene", str5);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(awemeById)));
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        String str6 = "";
        if (awemeById == null || (mixId = awemeById.getMixId()) == null) {
            mixId = "";
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", mixId);
        if (awemeById != null && (mixInfo = awemeById.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str6 = string;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_order", str6);
        if (C1693080u3D.LJIIJJI(awemeById)) {
            ILongVideoPlusService.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, awemeById, str2));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("split_screen_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logSplitPanelStayTime", "(Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(String toStatus, Aweme aweme, boolean z, String str, String str2, String str3, float f, float f2, float f3, float f4, HashMap map) {
        Integer numValueOf;
        String mixId;
        String string;
        Video video;
        int duration;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        String authorUid = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("ancestor_enter_from", str2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("to_status", toStatus);
        eventMapBuilderNewBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZ(aweme) ? 1 : 0);
        boolean z2 = true;
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        String str4 = "";
        if (aweme == null || (mixId = aweme.getMixId()) == null) {
            mixId = "";
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", mixId);
        if (aweme == null || (mixInfo = aweme.getMixInfo()) == null || (mixStatisStruct = mixInfo.statis) == null || (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("compilation_order", string);
        if (aweme == null || !aweme.isStory()) {
            z2 = false;
        }
        if (z2) {
            str4 = "fast_video";
        }
        eventMapBuilderNewBuilder.appendParam("fast_video", str4);
        eventMapBuilderNewBuilder.appendParam("group_id", C1695730u7U.LJJI(aweme));
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
        eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
        eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        String strLJIIJ = FeedPinchService.INSTANCE.getSpeedService().LJIIJ(aweme, str2);
        if (strLJIIJ != null) {
            eventMapBuilderNewBuilder.appendParam("ad_type", strLJIIJ);
        }
        if (Intrinsics.areEqual(str3, "landscape_mode_long_press")) {
            if (Float.isNaN(f)) {
                f = 0.0f;
            }
            eventMapBuilderNewBuilder.appendParam("long_press_x", Float.valueOf(f));
            if (Float.isNaN(f2)) {
                f2 = 0.0f;
            }
            eventMapBuilderNewBuilder.appendParam("long_press_y", Float.valueOf(f2));
            if (Float.isNaN(f3)) {
                f3 = 0.0f;
            }
            eventMapBuilderNewBuilder.appendParam("long_press_x_leave", Float.valueOf(f3));
            if (Float.isNaN(f4)) {
                f4 = 0.0f;
            }
            eventMapBuilderNewBuilder.appendParam("long_press_y_leave", Float.valueOf(f4));
        }
        if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0) {
            eventMapBuilderNewBuilder.appendParam("item_duration", duration / 1000);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logChangeSpeedMode", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;FFFFLjava/util/HashMap;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0279  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme r8, com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r9, java.lang.String r10, boolean r11, boolean r12, java.lang.String r13, java.lang.Integer r14, int r15, int r16, java.lang.Boolean r17, java.lang.Boolean r18, java.util.HashMap r19, X.C2335008yf r20) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09CE.LJIILJJIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem, java.lang.String, boolean, boolean, java.lang.String, java.lang.Integer, int, int, java.lang.Boolean, java.lang.Boolean, java.util.HashMap, X.08yf):void");
    }
}
