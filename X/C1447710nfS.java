package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.gamepromote.IGameRoomSaveState;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.preview.api.StartLiveApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447710nfS {
    public static Room LIZ;
    public static Map<String, String> LIZIZ = new LinkedHashMap();
    public static String LIZJ = "";
    public static List<Long> LIZLLL = new ArrayList();
    public static List<Long> LJ;
    public static LiveMode LJFF;

    public static boolean LJFF() {
        return C1433410nIO.LIZ.getValue().booleanValue();
    }

    static {
        new ArrayList();
        LJFF = LiveMode.VIDEO;
    }

    public static Observable LIZ() {
        Object objYl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (objYl1 = roomContextLIZLLL.Yl1()) == null) {
            objYl1 = LiveMode.VIDEO;
        }
        Map<String, String> mapLIZ = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        String str = mapLIZ.get(objYl1);
        if (str == null) {
            str = "";
        }
        Observable<C1449230nhu<Room>> observableSubscribeOn = ((StartLiveApi) LiveBroadcastBaseClient.LIZ(StartLiveApi.class)).continueRoom(str).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static Observable LIZIZ() {
        Object objYl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (objYl1 = roomContextLIZLLL.Yl1()) == null) {
            objYl1 = LiveMode.VIDEO;
        }
        Map<String, String> mapLIZ = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        String str = mapLIZ.get(objYl1);
        if (str == null) {
            str = "";
        }
        Observable<C12M5<Room>> observableSubscribeOn = ((StartLiveApi) LiveBroadcastBaseClient.LIZ(StartLiveApi.class)).continueRoomWithPb(str).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static void LIZLLL() {
        Room currentRoom;
        Integer value;
        ILiveRoomService iLiveRoomService;
        Room currentRoom2;
        LiveMode value2;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm1;
        ALogger.i("AnchorStableMode", "handleLowMemory");
        if (!C1447770nfY.LIZ.getValue().booleanValue() || !C1433410nIO.LIZ.getValue().booleanValue()) {
            C1437850nPY c1437850nPY = C1437850nPY.LIZ;
            if (!c1437850nPY.getValue().LIZIZ() || !c1437850nPY.getValue().LIZ()) {
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZ = LivePluginProperties.LIVE_LAST_START_LIVE_TIMESTAMP.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        if (jCurrentTimeMillis - lLIZ.longValue() < LIVE_BROADCAST_STABLE_MODE_PUSH_INTERVAl.INSTANCE.getValue().longValue() || (currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom()) == null || currentRoom.visibilityRange == 11) {
            return;
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtCm1 = roomContextLIZLLL.cm1()) != null) {
            value = interfaceC1162204ZtCm1.getValue();
        } else {
            value = null;
        }
        if ((value != null && (value.intValue() == 1 || value.intValue() == 2 || value.intValue() == 3)) || (iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class)) == null || (currentRoom2 = iLiveRoomService.getCurrentRoom()) == null) {
            return;
        }
        String strValueOf = String.valueOf(currentRoom2.getId());
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_BROADCAST_RESTART_NOTICE_ROOM_ID;
        if (Intrinsics.areEqual(strValueOf, pluginProperty.LIZ())) {
            return;
        }
        InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
        if (interfaceC647480PLb != null && interfaceC647480PLb.LJJIIJ("restart")) {
            String sceneName = LJFF.sceneName;
            Intrinsics.checkNotNullExpressionValue(sceneName, "sceneName");
            if (interfaceC647480PLb.LLLF(sceneName) != null) {
                return;
            }
        }
        ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).showInnerPush(5);
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0nfa
        });
        C289910BHu.LJ(pluginProperty, String.valueOf(currentRoom2.getId()));
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 == null || (interfaceC1702306eoYl1 = roomContextLIZLLL2.Yl1()) == null || (value2 = interfaceC1702306eoYl1.getValue()) == null) {
            value2 = LiveMode.VIDEO;
        }
        LJFF = value2;
        if (value2 == LiveMode.SCREEN_RECORD) {
            C1448200ngF.LIZIZ("stuck", "live_restart", new LinkedHashMap());
        } else {
            if (LJFF != LiveMode.VIDEO) {
                return;
            }
            C1448200ngF.LIZIZ("storage", "live_restart", new LinkedHashMap());
        }
    }

    public static void LJI(Context context) {
        Uri uri = Uri.parse("sslocal://video_record?record_type=live&record_tab_only=true");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLive ");
        sb.append(uri);
        ALogger.d("LiveBroadcastRestartHelper", StringBuilderCache.release(sb));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    public static void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gson = GsonHelper.get();
        C1447720nfT c1447720nfT = new C1447720nfT();
        c1447720nfT.LJI(LIZLLL);
        c1447720nfT.LJIIIIZZ();
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OoT
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c1447720nfT.LJII(value.booleanValue());
        c1447720nfT.LJIIIZ(System.currentTimeMillis());
        c1447720nfT.LJFF(context.hashCode());
        String json = GsonProtectorUtils.toJson(gson, c1447720nfT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk1128://webcast_restart_live?restart_config=");
        sb.append(json);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startLive ");
        sb2.append(uri);
        ALogger.d("LiveBroadcastRestartHelper", StringBuilderCache.release(sb2));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a3  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1447710nfS.LJII(android.content.Context):void");
    }

    public static Intent LIZJ(Context context, Room room, C1447720nfT c1447720nfT, boolean z) {
        Intent intent;
        String str;
        InterfaceC639530Ow0 interfaceC639530Ow0StartLiveManager;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEl1;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        MiniAppEntrancePermissionResponse value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value2;
        LiveMode liveMode = LJFF;
        LiveMode liveMode2 = LiveMode.SCREEN_RECORD;
        if (liveMode == liveMode2) {
            Intent intent2 = new Intent(context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(6));
            Boolean boolLIZ = LivePluginProperties.LJJIJIL.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            intent = intent2.putExtra("hotsoon.intent.extra.IS_LANDSCAPE", boolLIZ.booleanValue());
        } else {
            intent = new Intent(context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(5));
        }
        Intrinsics.checkNotNull(intent);
        intent.putExtra("extra_start_live_restart_is_cold", z);
        intent.putExtra("extra_start_live_restart_initial_time", c1447720nfT.LJ());
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk1.getValue()) != null) {
            intent.putExtra("extra_mini_app_mounted_params", value2);
        }
        MemoryStatus memoryStatus = ((IMiddlewareOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getMemoryStatus();
        if (memoryStatus != null) {
            intent.putExtra("extra_mini_app_memory_switch_status", memoryStatus);
        }
        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ2.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            intent.putExtra("extra_mini_app_entrance_info", value);
        }
        C1462200o2p c1462200o2pLIZ3 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ3 != null && (interfaceC1162204ZtEl1 = c1462200o2pLIZ3.el1()) != null) {
            intent.putExtra("extra_mini_app_support_component_coexist", interfaceC1162204ZtEl1.getValue().booleanValue());
        }
        intent.putExtra("extra_mini_app_coexist_component_before_start", ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getCoexistComponent());
        Map<String, String> map = room.anchorAbMap;
        if (map != null) {
            str = map.get("audience_linkmic_continue");
        } else {
            str = null;
        }
        intent.putExtra("data_live_has_continue_room_data", Intrinsics.areEqual(str, "2"));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PREVIEW_ENABLE_AUTO_GL_RECYCLER_SP;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        if (LJFF == LiveMode.VIDEO) {
            intent.putExtra("extra_start_live_mode_intent", "VIDEO");
        }
        if (LJFF == liveMode2) {
            intent.putExtra("extra_start_live_mode_intent", "SCREEN_RECORD");
            intent.putExtra("hotsoon.intent.extra.PROJECTION_INTENT", BgBroadcastServiceImpl.getProjectionIntentForRestart());
        }
        intent.putExtra("extra_start_live_room_ready_intent", true);
        intent.putExtra("extra_start_live_optimization", false);
        C659710PnS.LIZIZ();
        ((IGameRoomSaveState) C1566205xx.LIZ.LIZIZ(IGameRoomSaveState.class)).H0(room);
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(room);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).s(room);
        }
        ((InterfaceC940870aTy) ServiceManager.LJIIJ(InterfaceC940870aTy.class)).LLIIJI().LJ();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((Activity) context).overridePendingTransition(0, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on room change, realStartLive, setPreviewSelectSticker, before: ");
        sb.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("on room change, realStartLive, setPreviewSelectSticker, after: ");
        sb2.append(System.currentTimeMillis());
        ALogger.d("LiveUxTracer", StringBuilderCache.release(sb2));
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (interfaceC639530Ow0StartLiveManager = iBroadcastService.startLiveManager()) != null) {
            ((C639520Ovz) interfaceC639530Ow0StartLiveManager).LIZIZ();
        }
        intent.putExtra("extra_start_live_restart", true);
        intent.putExtra("extra_start_live_restart_finish_other", c1447720nfT.LIZJ());
        return intent;
    }

    public static final void LJIIIIZZ(final Activity activity, final InterfaceC1446490ndU interfaceC1446490ndU, Room room, final C1447720nfT c1447720nfT, boolean z) {
        String str;
        List<Activity> allActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllActivity();
        Intrinsics.checkNotNullExpressionValue(allActivity, "getAllActivity(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allActivity, 10));
        Iterator<T> it = allActivity.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().hashCode()));
        }
        if (arrayList.contains(Integer.valueOf(c1447720nfT.LIZ()))) {
            GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0mw4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity2 = activity;
                    InterfaceC1446490ndU interfaceC1446490ndU2 = interfaceC1446490ndU;
                    Room room2 = C1447710nfS.LIZ;
                    Intrinsics.checkNotNull(room2);
                    C1447710nfS.LJIIIIZZ(activity2, interfaceC1446490ndU2, room2, c1447720nfT, false);
                }
            }, C637590Oss.LIZ.getValue().intValue());
            return;
        }
        LIZLLL = c1447720nfT.LIZIZ();
        PluginProperty<List<String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_RESTART_EFFECT_ID;
        List<Long> listLIZIZ = c1447720nfT.LIZIZ();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator<T> it2 = listLIZIZ.iterator();
        while (it2.hasNext()) {
            arrayList2.add(String.valueOf(((Number) it2.next()).longValue()));
        }
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, arrayList2);
        PluginProperty<String> pluginProperty2 = LivePluginProperties.LIVE_BROADCAST_RESTART_COMMON_INTERACT_EFFECT_MSG_ARG3;
        String str2 = LIZJ;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, str2);
        PluginProperty<Long> pluginProperty3 = LivePluginProperties.LIVE_BROADCAST_RESTART_ROOM_ID;
        Long lValueOf = Long.valueOf(room.getId());
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, lValueOf);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, LIZJ(activity, room, c1447720nfT, z));
            activity.overridePendingTransition(0, 0);
            interfaceC1446490ndU.LIZJ("", room);
            if (LJFF != LiveMode.SCREEN_RECORD) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("room_id", String.valueOf(room.getId()));
                linkedHashMap.put("anchor_id", room.getAnchorId());
                if (z) {
                    str = "cold";
                } else {
                    str = "hot";
                }
                linkedHashMap.put("restart_type", str);
                linkedHashMap.put("restart_duration", String.valueOf(System.currentTimeMillis() - c1447720nfT.LJ()));
                C2359291HGy.LIZLLL().sendLog("livesdk_live_restart_success", linkedHashMap, new Object[0]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.res29.liv658", "startContinueBroadcastActivity$openActivity", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
