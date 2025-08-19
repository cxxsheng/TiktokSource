package X;

import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.RefreshParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20139813kP {
    public static final void LJFF(ListenAwemeFragmentVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        EventMapBuilder eventMapBuilderLJIIIZ = LJIIIZ(vm, null);
        eventMapBuilderLJIIIZ.appendParam("click_method", "click_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_pause", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "clickVideoPauseEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
    }

    public static final void LJI(ListenAwemeFragmentVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        EventMapBuilder eventMapBuilderLJIIIZ = LJIIIZ(vm, null);
        eventMapBuilderLJIIIZ.appendParam("click_method", "click_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_video_play", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "clickVideoPlayEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
    }

    public static final void LJIILL(ListenAwemeFragmentVM vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        EventMapBuilder eventMapBuilderLJIIIZ = LJIIIZ(vm, null);
        eventMapBuilderLJIIIZ.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "videoTitleEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJIIJJI(ListenAwemeFragmentVM vm) {
        String str;
        Intrinsics.checkNotNullParameter(vm, "vm");
        EventMapBuilder eventMapBuilderLJIIIZ = LJIIIZ(vm, null);
        eventMapBuilderLJIIIZ.appendParam("tab_name", "");
        eventMapBuilderLJIIIZ.appendParam("sub_tab_name", "");
        int iIntValue = ((Number) ListenAwemePlayerUISimplityOptExperiment.LIZIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                str = "order";
            } else {
                str = "play_order";
            }
        } else {
            str = "play_list";
        }
        eventMapBuilderLJIIIZ.appendParam("text", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_list_click", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenListClickEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static EventMapBuilder LIZJ(EventMapBuilder eventMapBuilder, ListenAwemeNewPlayer listenAwemeNewPlayer) {
        PlayMethod playMethod;
        C20139313kK c20139313kK = listenAwemeNewPlayer.LJIJI;
        if (c20139313kK == null || (playMethod = c20139313kK.LIZIZ) == null) {
            playMethod = PlayMethod.DEFAULT;
        }
        return LIZIZ(eventMapBuilder, listenAwemeNewPlayer, playMethod, listenAwemeNewPlayer.LJIIJJI);
    }

    public static final void LJII(ListenAwemeFragmentVM vm, C20140813kZ c20140813kZ) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(vm, "vm");
        String aid = null;
        EventMapBuilder eventMapBuilderLJIIIZ = LJIIIZ(vm, null);
        if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderLJIIIZ.appendParam("deleted_group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_listen_list", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "deleteListenList", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/datasource/ListenFeedItem;)V", ProfileManager.VERSION);
    }

    public static final EventMapBuilder LJIIIIZZ(EventMapBuilder eventMapBuilder, ListenAwemeFragmentVM vm) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(vm, "vm");
        eventMapBuilder.appendParam("enter_from", vm.a.a);
        eventMapBuilder.appendParam("enter_method", vm.a.b);
        eventMapBuilder.appendParam("tab_name", vm.a.p);
        eventMapBuilder.appendParam("group_id", vm.a.g);
        eventMapBuilder.appendParam("author_id", vm.a.h);
        return eventMapBuilder;
    }

    public static final String LIZ(ListenAwemeFragmentVM listenAwemeFragmentVM, Aweme aweme) {
        String aid;
        Aweme aweme2;
        String str = listenAwemeFragmentVM.a.g;
        C20140813kZ c20140813kZ = (C20140813kZ) CollectionsKt___CollectionsKt.firstOrNull((List) listenAwemeFragmentVM.c.nl1());
        String aid2 = null;
        if (c20140813kZ != null && (aweme2 = c20140813kZ.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (str == null) {
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid, aid2)) {
                return "default";
            }
            return "slide";
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        if (Intrinsics.areEqual(str, aid2)) {
            return "click";
        }
        return "slide";
    }

    public static final EventMapBuilder LJIIJ(EventMapBuilder eventMapBuilder, ListenAwemeFragmentVM vm) {
        String aid;
        Aweme aweme;
        MixStruct mixInfo;
        String str;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(vm, "vm");
        eventMapBuilder.appendParam("enter_from", "listen_video");
        String str2 = vm.a.s;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("previous_page", str2);
        String str4 = vm.a.f10980t;
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilder.appendParam("previous_method", str4);
        String str5 = vm.a.g;
        if (str5 == null) {
            str5 = "";
        }
        eventMapBuilder.appendParam("from_group_id", str5);
        C20140813kZ c20140813kZYk1 = vm.Yk1();
        if (c20140813kZYk1 == null || (aweme2 = c20140813kZYk1.getAweme()) == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        C20140813kZ c20140813kZYk12 = vm.Yk1();
        if (c20140813kZYk12 != null && (aweme = c20140813kZYk12.getAweme()) != null && (mixInfo = aweme.getMixInfo()) != null && (str = mixInfo.mixId) != null) {
            str3 = str;
        }
        eventMapBuilder.appendParam("compilation_id", str3);
        return eventMapBuilder;
    }

    public static final EventMapBuilder LJIIIZ(ListenAwemeFragmentVM vm, Aweme aweme) {
        String aid;
        String uid;
        String string;
        String requestId;
        String str;
        String string2;
        String mid;
        String searchParams;
        String string3;
        PlayProgressStruct playProgressStruct;
        MixStruct mixInfo;
        Long lValueOf;
        Long lValueOf2;
        Music music;
        User author;
        Intrinsics.checkNotNullParameter(vm, "vm");
        C20140813kZ c20140813kZYk1 = vm.Yk1();
        Unit unit = null;
        if (aweme == null) {
            if (c20140813kZYk1 != null) {
                aweme = c20140813kZYk1.getAweme();
            } else {
                aweme = null;
            }
        }
        String strLIZ = LIZ(vm, aweme);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Pair[] pairArr = new Pair[15];
        boolean z = false;
        pairArr[0] = TuplesKt.to("previous_page", vm.a.a);
        pairArr[1] = TuplesKt.to("enter_from", vm.e);
        pairArr[2] = TuplesKt.to("previous_method", vm.a.b);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[3] = TuplesKt.to("group_id", aid);
        pairArr[4] = TuplesKt.to("from_group_id", vm.a.g);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        pairArr[5] = TuplesKt.to("author_id", uid);
        pairArr[6] = TuplesKt.to("action_type", strLIZ);
        if (c20140813kZYk1 != null) {
            string = Integer.valueOf(c20140813kZYk1.LIZ()).toString();
        } else {
            string = null;
        }
        pairArr[7] = TuplesKt.to("is_recommend", string);
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        pairArr[8] = TuplesKt.to("impr_id", requestId);
        if (AppMonitor.INSTANCE.isAppBackground()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[9] = TuplesKt.to("is_background_mode", str);
        if (aweme != null) {
            string2 = Integer.valueOf(aweme.getAwemeType()).toString();
        } else {
            string2 = null;
        }
        pairArr[10] = TuplesKt.to("aweme_type", string2);
        pairArr[11] = TuplesKt.to("model_name", vm.a.f10979m);
        pairArr[12] = TuplesKt.to("background_type", "listen_video");
        if (c20140813kZYk1 != null && c20140813kZYk1.modelType() == 1) {
            z = true;
        }
        pairArr[13] = TuplesKt.to("is_extend_style", C427220GiL.LIZ(z));
        if (aweme != null && (music = aweme.getMusic()) != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        pairArr[14] = TuplesKt.to("music_id", mid);
        HashMap<? extends String, ? extends String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
            mapHashMapOf.put("compilation_id", mixInfo.mixId);
            mapHashMapOf.put("mix_id", mixInfo.mixId);
            mapHashMapOf.put("from_mix_id", vm.a.u);
            mapHashMapOf.put("listen_rank", String.valueOf(vm.x));
            MixStatisStruct mixStatisStruct = mixInfo.statis;
            if (mixStatisStruct != null) {
                lValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
            } else {
                lValueOf = null;
            }
            mapHashMapOf.put("compilation_order", String.valueOf(lValueOf));
            MixStatisStruct mixStatisStruct2 = mixInfo.statis;
            if (mixStatisStruct2 != null) {
                lValueOf2 = Long.valueOf(mixStatisStruct2.updatedToEpisode);
            } else {
                lValueOf2 = null;
            }
            mapHashMapOf.put("compilation_all", String.valueOf(lValueOf2));
        }
        try {
            EntranceParam entranceParam = vm.a;
            if (entranceParam.q != null) {
                mapHashMapOf.putAll(C8357038e.LIZ(entranceParam));
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.mob.MobKt", "listenAwemeBasicParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = "";
        if (ContinuePlayTimeMobExp.LIZ()) {
            if (aweme == null || (playProgressStruct = aweme.playProgress) == null || (string3 = Long.valueOf(playProgressStruct.playProgress).toString()) == null) {
                string3 = "";
            }
            mapHashMapOf.put("server_progress_moment", string3);
        }
        FeedParam feedParam = vm.d;
        if (feedParam != null && (searchParams = feedParam.getSearchParams()) != null) {
            str2 = searchParams;
        }
        mapHashMapOf.put("search_params", str2);
        eventMapBuilder.appendParam(mapHashMapOf);
        for (Map.Entry<String, Object> entry : C13MB.LIZ(AppContextManager.INSTANCE.getApplicationContext()).entrySet()) {
            eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        return eventMapBuilder;
    }

    public static final void LIZLLL(ListenAwemeFragmentVM vm, String actionType, String actionMethod) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(actionMethod, "actionMethod");
        EventMapBuilder eventMapBuilderLJIIIZ = LJIIIZ(vm, null);
        eventMapBuilderLJIIIZ.appendParam("action_type", actionType);
        eventMapBuilderLJIIIZ.appendParam("action_method", actionMethod);
        eventMapBuilderLJIIIZ.appendParam("background_type", "listen_video");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_progress_speed", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "changeProgressSpeedEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJ(com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM r7, com.ss.android.ugc.aweme.listen.player.AudioPlayMode r8, java.lang.String r9) {
        /*
            java.lang.String r0 = "vm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "clickPosition"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r8 == 0) goto L48
            int[] r1 = X.C20138813kF.LIZ
            int r0 = r8.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L45
            r0 = 2
            if (r1 == r0) goto L42
            r0 = 3
            if (r1 != r0) goto L48
            java.lang.String r2 = "reverse_play"
        L1f:
            java.lang.String r3 = "click_play_status"
            r0 = 0
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = LJIIIZ(r7, r0)
            java.lang.String r0 = "to_status"
            r1.appendParam(r0, r2)
            java.lang.String r0 = "click_position"
            r1.appendParam(r0, r9)
            java.util.Map r4 = r1.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.listen.v2.mob.MobKt"
            java.lang.String r6 = "com.ss.android.ugc.aweme.listen.v2.mob.MobKt"
            java.lang.String r7 = "clickPlayStatusEvent"
            java.lang.String r8 = "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/player/AudioPlayMode;Ljava/lang/String;)V"
            java.lang.String r9 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            return
        L42:
            java.lang.String r2 = "loop_play"
            goto L1f
        L45:
            java.lang.String r2 = "auto_play"
            goto L1f
        L48:
            java.lang.String r2 = ""
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20139813kP.LJ(com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM, com.ss.android.ugc.aweme.listen.player.AudioPlayMode, java.lang.String):void");
    }

    public static final EventMapBuilder LIZIZ(EventMapBuilder eventMapBuilder, ListenAwemeNewPlayer player, PlayMethod playMethod, float f) {
        int i;
        String str;
        boolean z;
        String str2;
        String str3;
        Aweme aweme;
        String str4;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(playMethod, "playMethod");
        if (eventMapBuilder == null) {
            eventMapBuilder = new EventMapBuilder();
        }
        AudioPlayMode value = player.LJII.r.getValue();
        if (value == null) {
            i = -1;
        } else {
            i = C20138813kF.LIZ[value.ordinal()];
        }
        String str5 = "";
        boolean z2 = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "";
                } else {
                    str = "reverse_play";
                }
            } else {
                str = "loop_play";
            }
        } else {
            str = "auto_play";
        }
        boolean z3 = false;
        if (f == 0.5f) {
            str2 = "0.5";
        } else if (f == 0.75f) {
            str2 = "0.75";
        } else {
            if (f == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            str2 = "1.0";
            if (!z) {
                if (f == 1.25f) {
                    str2 = "1.25";
                } else if (f == 1.5f) {
                    str2 = "1.5";
                } else if (f == 2.0f) {
                    str2 = "2.0";
                } else if (f == 3.0f) {
                    str2 = UPnP.VERSION;
                }
            }
        }
        String str6 = null;
        switch (C20138813kF.LIZIZ[playMethod.ordinal()]) {
            case 1:
                str6 = "slide_up";
                break;
            case 2:
            case 3:
                str6 = "slide_down";
                break;
            case 4:
                str6 = "slide_left";
                break;
            case 5:
            case 6:
                str6 = "slide_right";
                break;
        }
        RefreshParam refreshParam = player.LJII.b;
        if (refreshParam != null && (str4 = refreshParam.b) != null) {
            str5 = str4;
        }
        if (player.LJJIJ) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilder.appendParam("play_status", str);
        eventMapBuilder.appendParam("speed_mode", str2);
        C20140813kZ c20140813kZYk1 = player.LJII.Yk1();
        if (c20140813kZYk1 != null && (aweme = c20140813kZYk1.getAweme()) != null) {
            List<C20138913kG> list = LocalAddPlayingListCacheManager.LIZIZ;
            if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                z2 = false;
                z3 = z2;
            } else {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C20138913kG) it.next()).LIZ, aweme.getAid())) {
                        z3 = z2;
                    }
                }
                z2 = false;
                z3 = z2;
            }
        }
        eventMapBuilder.appendParam("is_add_tobe_play", C427220GiL.LIZ(z3));
        eventMapBuilder.appendParam("queue_name", str5);
        eventMapBuilder.appendParam("slide_method", str6);
        String desc = playMethod.getDesc();
        if (desc != null) {
            eventMapBuilder.appendParam("enter_method", desc);
        }
        eventMapBuilder.appendParam("is_audio_style", str3);
        return eventMapBuilder;
    }

    public static final void LJIIL(long j, String enterFrom, String previousPage, String refreshType, String pageType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("type", refreshType);
        eventMapBuilderNewBuilder.appendParam("page_type", pageType);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("perceptible_load_more", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenPerceptibleLoadingMoreEvent", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJIILIIL(int i, long j, boolean z, String type, String str, String str2) {
        int i2;
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("cost", j);
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("success", i2);
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("status_code", i);
        eventMapBuilderNewBuilder.appendParam("status_message", str);
        eventMapBuilderNewBuilder.appendParam("log_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_recommend_api_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenRecommendApiEvent", "(JZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LJIILJJIL(int i, int i2, int i3, long j, String previousPage, String enterFrom, String type, String errorMessage, String path, String str, String isPreload) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(isPreload, "isPreload");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("cost", j);
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        eventMapBuilderNewBuilder.appendParam("log_id", str);
        eventMapBuilderNewBuilder.appendParam("cursor", i2);
        eventMapBuilderNewBuilder.appendParam("list_count", i3);
        eventMapBuilderNewBuilder.appendParam("is_preload", isPreload);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_recommend_api_monitor_v2", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenRecommendApiEventV2", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", ProfileManager.VERSION);
    }
}
