package com.bytedance.android.live;

import X.C1486130ofQ;
import X.C1606010rmm;
import X.C1617660s5Z;
import X.C1617840s5r;
import X.C1617850s5s;
import X.C1749606mR;
import X.C1756906nc;
import X.C18354070r;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C941030aUE;
import X.InterfaceC1894107Ng;
import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.MatchShareApi;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.helper.LiveShareHelper;
import com.bytedance.android.live.landscape.LandscapeShareActivity;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.portrait.PortraitShareActivity;
import com.bytedance.android.live.room.api.IMatchShareService;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionResponseDataSingle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class MatchShareService implements IMatchShareService {
    public static final C1617840s5r Companion = new Object() { // from class: X.0s5r
    };

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public boolean allowQuickRecordShare() {
        return !PadConfigUtils.LIZJ();
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public boolean allowQuickShotShare() {
        return !PadConfigUtils.LIZJ();
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public Pair<Integer, String> openPushGuideDialogForSaas() {
        return TuplesKt.to(0, "not saas");
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordFinish() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screencap_finish", null, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordShareDialogClick() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_sjb", ProfileManager.VERSION));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screencap_floating_window_click", mapMutableMapOf, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickShotShareDialogClick() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screenshot_floating_window_click", null, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickShotBtnShow(DataCenter dataCenter) {
        if (dataCenter != null) {
            new C1749606mR(dataCenter).LIZIZ("livesdk_screenshot_icon_show", null);
        }
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordBtnShow(DataCenter dataCenter) {
        if (dataCenter != null) {
            new C1749606mR(dataCenter).LIZIZ("livesdk_screencap_icon_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_sjb", ProfileManager.VERSION)));
        }
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logMatchSharePublishPageShow(HashMap<String, String> map) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "show";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_content_publish_page_show", map, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordAudioOpen(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screenrecord_audio_open", params, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordTaskFinish(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screenrecord_finish", params, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordTaskFinish201(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screenrecord_finish_201", params, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickShotBtnClick(long j) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_time", String.valueOf(j)));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screenshot_icon_click", mapMutableMapOf, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickShotFinish(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screenshot_finish", params, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordBtnClick(long j) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_sjb", ProfileManager.VERSION), TuplesKt.to("click_time", String.valueOf(j)));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screencap_icon_click", mapMutableMapOf, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickShotShareDialogShow(long j) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_time", String.valueOf(j)), TuplesKt.to("start_duration", String.valueOf(System.currentTimeMillis() - j)));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "show";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screenshot_floating_window_show", mapMutableMapOf, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void logQuickRecordShareDialogShow(long j, long j2) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_sjb", ProfileManager.VERSION), TuplesKt.to("click_time", String.valueOf(j)), TuplesKt.to("record_duration", String.valueOf(j2)), TuplesKt.to("show_share_dialog_duration", String.valueOf(System.currentTimeMillis() - j)));
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "show";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLogNoPrefix("livesdk_screencap_floating_window_show", mapMutableMapOf, c274780Aj3, Room.class);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public HashMap<String, String> generateShareLogParams(DataCenter dataCenter, String enterFromMerge) {
        String ownerUserIdString;
        String idStr;
        String str;
        Map<? extends String, ? extends String> linkedHashMap;
        Map<? extends String, ? extends String> linkedHashMap2;
        Map<String, String> mapLIZLLL;
        Map<String, String> mapLIZLLL2;
        IHostUser iHostUserUser;
        String curUserId;
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        HashMap<String, String> map = new HashMap<>();
        Room room = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        }
        map.put("enter_from_merge", enterFromMerge);
        String str2 = "";
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        map.put("anchor_id", ownerUserIdString);
        if (room == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        map.put("room_id", idStr);
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (iHostUserUser = c1486130ofQ.user()) != null && (curUserId = iHostUserUser.getCurUserId()) != null) {
            str2 = curUserId;
        }
        map.put("user_id", str2);
        if (room != null) {
            str = "live";
        } else {
            str = "replay";
        }
        map.put("room_type", str);
        if (room != null) {
            map.putAll(C2359291HGy.LIZLLL().getFilter(Room.class).getMap());
            Map<String, String> map2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap();
            if (map2 != null) {
                map.putAll(map2);
            }
            VSRoomLog vSRoomLogBuildVSRoomLog = VSRoomLog.LJJIL.buildVSRoomLog(room);
            vSRoomLogBuildVSRoomLog.LJIILIIL = DataCenterExtensionsKt.isPortrait(dataCenter, true) ? 1 : 0;
            map.putAll(vSRoomLogBuildVSRoomLog.LIZIZ());
        } else if (dataCenter != null) {
            InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
            if (interfaceC1894107NgLJFF == null || (mapLIZLLL2 = interfaceC1894107NgLJFF.LIZLLL(dataCenter, ReplayEpisodeLog.class)) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLIZLLL2)) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            map.putAll(linkedHashMap);
            InterfaceC1894107Ng interfaceC1894107NgLJFF2 = C1756906nc.LJFF();
            if (interfaceC1894107NgLJFF2 == null || (mapLIZLLL = interfaceC1894107NgLJFF2.LIZLLL(dataCenter, C18354070r.class)) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(mapLIZLLL)) == null) {
                linkedHashMap2 = new LinkedHashMap<>();
            }
            map.putAll(linkedHashMap2);
            return map;
        }
        return map;
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void showShareDialog(FragmentActivity activity, MatchShareParam shareParam, CollectionItem collectionItem) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareParam, "shareParam");
        Intrinsics.checkNotNullParameter(collectionItem, "collectionItem");
        LiveShareHelper.LIZIZ(activity, shareParam, collectionItem, new HashMap());
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void launchMatchShare(Context context, boolean z, MatchShareParam shareParam) {
        Class cls;
        Activity activity;
        Activity activity2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareParam, "shareParam");
        if (z) {
            cls = LandscapeShareActivity.class;
        } else {
            cls = PortraitShareActivity.class;
        }
        Intent intent = new Intent(context, (Class<?>) cls);
        C1617850s5s.LIZ = shareParam;
        if (z) {
            if ((context instanceof Activity) && (activity2 = (Activity) context) != null) {
                activity2.overridePendingTransition(R.anim.__res_0x7f01037a, 0);
            }
        } else if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.overridePendingTransition(R.anim.__res_0x7f010379, 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void launchVsMultiPosterShare(boolean z, List<String> sharePosterList, String logExtra, String logReflowExtra) {
        Intrinsics.checkNotNullParameter(sharePosterList, "sharePosterList");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(logReflowExtra, "logReflowExtra");
        RxBus.LIZJ().LIZ(new C1617660s5Z(logExtra, logReflowExtra, sharePosterList, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0072  */
    @Override // com.bytedance.android.live.room.api.IMatchShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void launchMatchTicketShare(android.app.Activity r32, boolean r33, java.lang.String r34, java.lang.String r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.MatchShareService.launchMatchTicketShare(android.app.Activity, boolean, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    @Override // com.bytedance.android.live.room.api.IMatchShareService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void launchMatchShareByRoomId(android.content.Context r28, java.lang.String r29, int r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, boolean r34) throws java.lang.NumberFormatException {
        /*
            r27 = this;
            java.lang.String r0 = "context"
            r4 = r28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "enterFrom"
            r6 = r29
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0s5q r0 = new X.0s5q     // Catch: java.lang.Exception -> L22
            r0.<init>()     // Catch: java.lang.Exception -> L22
            java.lang.reflect.Type r1 = r0.getType()     // Catch: java.lang.Exception -> L22
            com.google.gson.Gson r0 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L22
            r2 = r31
            java.lang.Object r2 = r0.fromJson(r2, r1)     // Catch: java.lang.Exception -> L22
            goto L33
        L22:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.mat5"
            java.lang.String r0 = "laumatshbroid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L33:
            java.util.List r2 = (java.util.List) r2
            r3 = r30
            if (r2 == 0) goto L4f
            if (r3 < 0) goto Lb9
            int r0 = r2.size()
            if (r3 >= r0) goto Lb9
            java.lang.Object r0 = r2.get(r3)
        L45:
            com.bytedance.android.livesdkapi.depend.model.match.CollectionItem r0 = (com.bytedance.android.livesdkapi.depend.model.match.CollectionItem) r0
            if (r0 == 0) goto L4f
            java.lang.String r5 = r0.getCollectionId()
            if (r5 != 0) goto L51
        L4f:
            java.lang.String r5 = ""
        L51:
            com.bytedance.android.livesdk.vs.model.MatchShareParam r8 = new com.bytedance.android.livesdk.vs.model.MatchShareParam
            r14 = 0
            r16 = 0
            r1 = 0
            java.lang.String r9 = ""
            r10 = r9
            r11 = r9
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            com.bytedance.android.livesdk.chatroom.ui.VideoViewParams r13 = new com.bytedance.android.livesdk.chatroom.ui.VideoViewParams
            r0 = 0
            r13.<init>(r1, r1, r1, r0)
            r18 = r9
            com.bytedance.android.livesdk.vs.model.PublishParam r0 = new com.bytedance.android.livesdk.vs.model.PublishParam
            r7 = 4
            r0.<init>(r9, r9, r7, r1)
            java.util.HashMap r23 = new java.util.HashMap
            r23.<init>()
            r15 = r14
            r19 = r14
            r20 = r1
            r21 = r0
            r22 = r9
            r24 = r1
            r25 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25)
            r8.a = r6
            r8.b = r5
            r8.d = r2
            r8.e = r14
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = new com.bytedance.android.livesdkapi.depend.model.live.Room
            r5.<init>()
            if (r32 == 0) goto Lb6
            long r0 = java.lang.Long.parseLong(r32)
        L96:
            r5.setId(r0)
            r8.setRoom(r5)
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r0 = new com.bytedance.android.livesdkapi.depend.model.live.episode.Episode
            r0.<init>()
            r1 = r33
            r0.idStr = r1
            r8.g = r0
            com.bytedance.android.livesdk.vs.model.SearchPanelParam r0 = new com.bytedance.android.livesdk.vs.model.SearchPanelParam
            r0.<init>(r3, r2)
            r8.j = r0
            r0 = r34
            r1 = r27
            r1.launchMatchShare(r4, r0, r8)
            return
        Lb6:
            r0 = 0
            goto L96
        Lb9:
            com.bytedance.android.livesdkapi.depend.model.match.CollectionItem r0 = new com.bytedance.android.livesdkapi.depend.model.match.CollectionItem
            r0.<init>()
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.MatchShareService.launchMatchShareByRoomId(android.content.Context, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    @Override // com.bytedance.android.live.room.api.IMatchShareService
    public void launchMatchShareByCollectionId(final Context context, final String enterFrom, final Room room, final Episode episode, final boolean z, final String collectionId, String episodeId, final String contentType, final HashMap<String, String> logParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(logParam, "logParam");
        Observable<C941030aUE<CollectionResponseDataSingle>> collectionDataByCollectionId = ((MatchShareApi) LiveClient.get().getService(MatchShareApi.class)).getCollectionDataByCollectionId(collectionId, episodeId);
        if (collectionDataByCollectionId != null) {
            collectionDataByCollectionId.subscribe(new AConsumerS119S0100000_32((Function1) new Function1<C941030aUE<CollectionResponseDataSingle>, Unit>() { // from class: com.bytedance.android.live.MatchShareService.launchMatchShareByCollectionId.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<CollectionResponseDataSingle> c941030aUE) {
                    CollectionResponseDataSingle collectionResponseDataSingle;
                    CollectionItem collectionItem;
                    C941030aUE<CollectionResponseDataSingle> c941030aUE2 = c941030aUE;
                    if (c941030aUE2 != null && (collectionResponseDataSingle = c941030aUE2.data) != null && (collectionItem = collectionResponseDataSingle.getCollectionItem()) != null) {
                        String str = collectionId;
                        MatchShareService matchShareService = this;
                        Context context2 = context;
                        boolean z2 = z;
                        String str2 = enterFrom;
                        Room room2 = room;
                        Episode episode2 = episode;
                        String str3 = contentType;
                        HashMap<String, String> map = logParam;
                        collectionItem.setCollectionId(str);
                        MatchShareParam matchShareParam = new MatchShareParam("", "", "", new ArrayList(), new VideoViewParams(0, 0, 0, 0.0f), null, null, 0L, "", null, 0, new PublishParam("", "", 4, 0), "", new HashMap(), false, 0L);
                        matchShareParam.a = str2;
                        matchShareParam.b = str;
                        matchShareParam.d = CollectionsKt__CollectionsKt.mutableListOf(collectionItem);
                        matchShareParam.setRoom(room2);
                        matchShareParam.g = episode2;
                        Intrinsics.checkNotNullParameter(str3, "<set-?>");
                        matchShareParam.f6917m = str3;
                        Intrinsics.checkNotNullParameter(map, "<set-?>");
                        matchShareParam.n = map;
                        matchShareService.launchMatchShare(context2, z2, matchShareParam);
                    }
                    return Unit.INSTANCE;
                }
            }, 4), new AConsumerS119S0100000_32((Function1) AFLambdaS380S0000000_22.get$arr$(16), 4));
        }
    }
}
