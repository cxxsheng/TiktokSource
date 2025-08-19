package com.bytedance.android.live.broadcastgame.xplay;

import X.C04YG;
import X.C0PB3;
import X.C0PBD;
import X.C1458540nwv;
import X.C1464310o6E;
import X.C1464610o6i;
import X.C1465740o8X;
import X.C1466830oAI;
import X.C1466890oAO;
import X.C1467060oAf;
import X.C1467080oAh;
import X.C1606010rmm;
import X.C1951107dq;
import X.C400100Ffh;
import X.InterfaceC1162204Zt;
import X.InterfaceC1462520o3L;
import X.InterfaceC1465670o8Q;
import X.InterfaceC1467050oAe;
import X.InterfaceC1467090oAi;
import X.InterfaceC644650PAe;
import X.InterfaceC651700PaX;
import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.network.AnchorGameNetApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.littlewindow.XplayLittleWindowService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.ALambdaS80S0201000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class XplayGlobalServiceImpl implements InterfaceC1465670o8Q {
    public static final XplayGlobalServiceImpl LIZ = new XplayGlobalServiceImpl();
    public static final LinkedHashSet<InterfaceC651700PaX> LIZIZ = new LinkedHashSet<>();
    public static C1466890oAO LIZJ;

    @Override // X.InterfaceC1465670o8Q
    public final boolean LJI() {
        if (LJIILJJIL() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1465670o8Q
    public final InterfaceC651700PaX LJIILJJIL() {
        return (InterfaceC651700PaX) CollectionsKt___CollectionsKt.firstOrNull(LIZIZ);
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LIZJ() {
        IXplayMainService iXplayMainService;
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null && (iXplayMainService = (IXplayMainService) interfaceC651700PaXLJIILJJIL.getService(IXplayMainService.class)) != null) {
            iXplayMainService.LIZJ();
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LIZLLL() {
        InterfaceC1467050oAe interfaceC1467050oAe;
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null && (interfaceC1467050oAe = (InterfaceC1467050oAe) interfaceC651700PaXLJIILJJIL.getService(InterfaceC1467050oAe.class)) != null) {
            interfaceC1467050oAe.LIZLLL();
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIIIZZ() {
        XplayLittleWindowService xplayLittleWindowService;
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null && (xplayLittleWindowService = (XplayLittleWindowService) interfaceC651700PaXLJIILJJIL.getService(XplayLittleWindowService.class)) != null) {
            xplayLittleWindowService.LIZ();
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LIZIZ() {
        IHostOpenPlatformGameService openPlatformGameService;
        IXplayApi xplayApiV2;
        IHostApp iHostAppLJ = C1606010rmm.LIZIZ.LJ();
        if (iHostAppLJ != null && (openPlatformGameService = iHostAppLJ.getOpenPlatformGameService()) != null && (xplayApiV2 = openPlatformGameService.getXplayApiV2()) != null) {
            XplayLog.LIZJ("XplayGlobalService", "preloading Xplay plugin");
            xplayApiV2.initializeAsync(new IXplayApi.IXplayInitCallback() { // from class: X.0oAH
                @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                public final void onSuccess() {
                    XplayLog.LIZJ("XplayGlobalService", "preload success");
                }

                @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                public final void onFailure(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload failure: ");
                    sb.append(i);
                    XplayLog.LIZIZ("XplayGlobalService", StringBuilderCache.release(sb));
                }
            }, true);
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJ(String stopReason) {
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        C1466890oAO c1466890oAO = LIZJ;
        if (c1466890oAO != null) {
            c1466890oAO.LIZIZ(stopReason);
        }
        LIZJ = null;
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LIZ(boolean z) {
        C1466890oAO c1466890oAO;
        if (LIVE_XPLAY_PAUSE_OR_RESUME_GAME_SWITCH.INSTANCE.getValue().booleanValue() && (c1466890oAO = LIZJ) != null) {
            c1466890oAO.LIZ(z);
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final void updateEnableAudioFrame(boolean z) {
        IXplayCoreService iXplayCoreService;
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null && (iXplayCoreService = (IXplayCoreService) interfaceC651700PaXLJIILJJIL.getService(IXplayCoreService.class)) != null) {
            iXplayCoreService.updateEnableAudioFrame(z);
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJII(C0PB3 extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        Set<C0PB3> set = C1467080oAh.LIZ;
        C1467080oAh.LIZ.remove(extension);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove extension: ");
        sb.append(extension);
        XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIIZ(C0PB3 extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        Set<C0PB3> set = C1467080oAh.LIZ;
        C1467080oAh.LIZ.add(extension);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add extension: ");
        sb.append(extension);
        XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIL(XplayScene newScene) {
        XplayLittleWindowService xplayLittleWindowService;
        Intrinsics.checkNotNullParameter(newScene, "newScene");
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null && (xplayLittleWindowService = (XplayLittleWindowService) interfaceC651700PaXLJIILJJIL.getService(XplayLittleWindowService.class)) != null) {
            xplayLittleWindowService.b.Zk1().setValue(newScene);
            xplayLittleWindowService.i.LIZ();
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final boolean LJIILIIL(XplayScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LinkedHashSet<InterfaceC651700PaX> linkedHashSet = LIZIZ;
        if (!(linkedHashSet instanceof Collection) || !linkedHashSet.isEmpty()) {
            Iterator<InterfaceC651700PaX> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (it.next().getScene() == scene) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIJJI(final Context context) throws NumberFormatException {
        long roomId;
        long j;
        long jLongValue;
        long j2;
        long j3;
        Long longOrNull;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(context, "context");
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        final Boolean boolLIZ = LivePluginProperties.LIVE_BROADCAST_START_CONTINUE.LIZ();
        if (value != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        Function7<String, Long, String, Long, String, String, String, Unit> function7 = new Function7<String, Long, String, Long, String, String, String, Unit>() { // from class: com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl$continuePlay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(7);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x00ae  */
            @Override // kotlin.jvm.functions.Function7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String r21, java.lang.Long r22, java.lang.String r23, java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) {
                /*
                    r20 = this;
                    r3 = r27
                    r13 = r26
                    r12 = r25
                    r0 = r24
                    r7 = r23
                    r1 = r22
                    r6 = r21
                    java.lang.String r6 = (java.lang.String) r6
                    java.lang.Number r1 = (java.lang.Number) r1
                    long r8 = r1.longValue()
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.Number r0 = (java.lang.Number) r0
                    long r10 = r0.longValue()
                    java.lang.String r12 = (java.lang.String) r12
                    java.lang.String r13 = (java.lang.String) r13
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.String r0 = "startId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "appId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "xplayGameId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "xplayRoomId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "liveScene"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    r2 = r20
                    java.lang.Boolean r1 = r2
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lae
                    com.bytedance.android.live.broadcastgame.api.xplay.XplayScene r0 = com.bytedance.android.live.broadcastgame.api.xplay.XplayScene.Video
                    int r0 = r0.getSceneId()
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 == 0) goto Lae
                    io.reactivex.subjects.PublishSubject<kotlin.Unit> r0 = X.C1467060oAf.LIZ
                    X.0Ooc r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0Ooc
                        static {
                            /*
                                X.0Ooc r0 = new X.0Ooc
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.0Ooc) X.0Ooc.LIZ X.0Ooc
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C634950Ooc.<clinit>():void");
                        }

                        {
                            /*
                                r3 = this;
                                java.lang.String r2 = "Xplay主播断播续玩能力开关"
                                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                                java.lang.String r0 = "live_xplay_anchor_crash_resume_enable"
                                r3.<init>(r0, r2, r1, r1)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C634950Ooc.<init>():void");
                        }
                    }
                    java.lang.Object r1 = r0.getValue()
                    java.lang.String r0 = "getValue(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r0 = r1.booleanValue()
                    if (r0 == 0) goto Lae
                    com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
                    java.lang.Class<com.bytedance.android.live.broadcastgame.xplay.XplayApi> r0 = com.bytedance.android.live.broadcastgame.xplay.XplayApi.class
                    java.lang.Object r14 = r1.getService(r0)
                    com.bytedance.android.live.broadcastgame.xplay.XplayApi r14 = (com.bytedance.android.live.broadcastgame.xplay.XplayApi) r14
                    long r15 = java.lang.Long.parseLong(r6)
                    r17 = r7
                    r18 = r8
                    io.reactivex.Single r1 = r14.continuePlay(r15, r17, r18)
                    io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
                    io.reactivex.Single r3 = r1.observeOn(r0)
                    com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl$continuePlay$1$1 r4 = new com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl$continuePlay$1$1
                    android.content.Context r5 = r3
                    r4.<init>()
                    Y.AConsumerS117S0100000_30 r2 = new Y.AConsumerS117S0100000_30
                    r0 = 311(0x137, float:4.36E-43)
                    r2.<init>(r4, r0)
                    com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl$continuePlay$1$2 r5 = new com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl$continuePlay$1$2
                    r5.<init>()
                    Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
                    r0 = 311(0x137, float:4.36E-43)
                    r1.<init>(r5, r0)
                    r3.subscribe(r2, r1)
                Lab:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lae:
                    com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl r0 = com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl.LIZ
                    r0 = r8
                    r2 = r10
                    r4 = r6
                    r5 = r7
                    r6 = r12
                    r7 = r13
                    com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl.LJIILLIIL(r0, r2, r4, r5, r6, r7)
                    goto Lab
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl$continuePlay$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        ConcurrentHashMap<String, String> concurrentHashMapLIZ = LivePluginProperties.LIVE_INTERACTIVE_GAME_STATUS.LIZ();
        if (concurrentHashMapLIZ != null) {
            String str = concurrentHashMapLIZ.get("open_app_status");
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            String str2 = concurrentHashMapLIZ.get("start_id");
            if (str2 == null) {
                str2 = "";
            }
            String str3 = concurrentHashMapLIZ.get(Constants.APP_ID);
            if (str3 == null) {
                str3 = "";
            }
            String str4 = concurrentHashMapLIZ.get("room_id");
            if (str4 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str4)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            String str5 = concurrentHashMapLIZ.get("open_conn_id");
            if (str5 != null) {
                j2 = Long.parseLong(str5);
            } else {
                j2 = 0;
            }
            String str6 = concurrentHashMapLIZ.get("xplay_game_id");
            if (str6 == null) {
                str6 = "";
            }
            String str7 = concurrentHashMapLIZ.get("xplay_room_id");
            if (str7 == null) {
                str7 = "";
            }
            String str8 = concurrentHashMapLIZ.get("live_scene");
            if (str8 == null) {
                str8 = "";
            }
            boolean z = true;
            if (str2.length() != 0 && !Intrinsics.areEqual(str2, "0") && str3.length() != 0) {
                j3 = 0;
                if (jLongValue != 0) {
                    z = false;
                }
            } else {
                j3 = 0;
            }
            if (j != j3 && !z && jLongValue == roomId) {
                function7.invoke(str2, Long.valueOf(jLongValue), str3, Long.valueOf(j2), str6, str7, str8);
                ALogger.i("InteractGameLocalStatusUtils", "notify xplay app stop to audience");
                InteractGameLocalStatusUtils.LIZJ("open_app_status", String.valueOf(j3));
            }
        }
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJFF(final C1464610o6i newEnv) throws Throwable {
        final boolean z;
        boolean z2;
        Long lLIZ;
        C400100Ffh c400100FfhLIZ;
        C0PBD linkMicGameFullLinkMonitor;
        InterfaceC644650PAe linkMicGameTraceUtils;
        InterfaceC1462520o3L linkMicGameLogUtils;
        IInteractGameService iInteractGameService;
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        if (LIZJ != null && (iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class)) != null) {
            iInteractGameService.stopRunningPlugin("start xplay plugin");
        }
        final C1466830oAI c1466830oAILIZLLL = C1467060oAf.LIZLLL(newEnv.LJII.LIZIZ);
        Boolean value = new SSettingKey<Boolean>() { // from class: X.04Y0
            {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean z3 = false;
        if (value.booleanValue() && newEnv.LJFF == XplayScene.Video) {
            z = true;
        } else {
            z = false;
        }
        C1465740o8X c1465740o8X = newEnv.LJIIIZ;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.live.broadcastgame.xplay.XplayGlobalServiceImpl$appendNewEnv$finalNewEnv$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z4;
                Long lLIZ2;
                C400100Ffh c400100FfhLIZ2;
                C1464610o6i c1464610o6i = newEnv;
                boolean z5 = true;
                if (newEnv.LIZLLL && (c1466830oAILIZLLL.LIZIZ() || z)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!newEnv.LIZLLL || !c1466830oAILIZLLL.LIZIZ() || !c1466830oAILIZLLL.LIZLLL()) {
                    z5 = false;
                }
                if (newEnv.LIZLLL && (c400100FfhLIZ2 = c1466830oAILIZLLL.LIZ()) != null) {
                    lLIZ2 = c400100FfhLIZ2.LIZ();
                } else {
                    lLIZ2 = null;
                }
                c1464610o6i.LJIIIZ = new C1465740o8X(z4, z5, lLIZ2, 831);
                return Unit.INSTANCE;
            }
        };
        if (c1465740o8X == null) {
            function0.invoke();
        } else {
            if (newEnv.LIZLLL && (c1466830oAILIZLLL.LIZIZ() || z)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1465740o8X.LJI = z2;
            if (newEnv.LIZLLL && c1466830oAILIZLLL.LIZIZ() && c1466830oAILIZLLL.LIZLLL()) {
                z3 = true;
            }
            c1465740o8X.LJII = z3;
            if (newEnv.LIZLLL && (c400100FfhLIZ = c1466830oAILIZLLL.LIZ()) != null) {
                lLIZ = c400100FfhLIZ.LIZ();
            } else {
                lLIZ = null;
            }
            c1465740o8X.LJIIJ = lLIZ;
        }
        C1466890oAO c1466890oAO = new C1466890oAO(newEnv);
        LIZJ = c1466890oAO;
        C1464610o6i c1464610o6i = c1466890oAO.LIZ;
        if (c1464610o6i.LJFF == XplayScene.TalkRoom && c1464610o6i.LIZLLL) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkMicGameLogUtils = iInteractService.getLinkMicGameLogUtils()) != null) {
                C1464310o6E c1464310o6E = c1466890oAO.LIZ.LJII;
                linkMicGameLogUtils.LIZIZ(c1464310o6E.LIZIZ, c1464310o6E.LIZJ);
            }
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && (linkMicGameTraceUtils = iInteractService2.getLinkMicGameTraceUtils()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gameId: ");
                sb.append(c1466890oAO.LIZ.LJII.LIZIZ);
                sb.append(", gameName: ");
                sb.append(c1466890oAO.LIZ.LJII.LIZJ);
                linkMicGameTraceUtils.LIZ(0, "onClickDanmuStartPlayButton", StringBuilderCache.release(sb), true);
            }
            IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService3 != null && (linkMicGameFullLinkMonitor = iInteractService3.getLinkMicGameFullLinkMonitor()) != null) {
                LinkMonitorData linkMonitorData = LinkMonitorData.ClickStartDanmuGameButton;
                C1464310o6E c1464310o6E2 = c1466890oAO.LIZ.LJII;
                linkMicGameFullLinkMonitor.LIZ(linkMonitorData, c1464310o6E2.LIZIZ, c1464310o6E2.LIZJ, 0, null, null, "first", Integer.valueOf(XplayGuestType.DEFAULT.getGuestType()), null);
            }
        }
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(c1466890oAO, 709);
        XplayCompositeTaskBuilderScopeImpl xplayCompositeTaskBuilderScopeImpl = new XplayCompositeTaskBuilderScopeImpl(AFLambdaS443S0000000_30.get$arr$(7));
        aLambdaS914S0100000_30.invoke(xplayCompositeTaskBuilderScopeImpl);
        xplayCompositeTaskBuilderScopeImpl.LIZ.invoke(xplayCompositeTaskBuilderScopeImpl, xplayCompositeTaskBuilderScopeImpl.LIZIZ).LIZ().LIZ().subscribe(new AActionS591S0100000_30(c1466890oAO, 13), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1466890oAO, 710), 322));
    }

    @Override // X.InterfaceC1465670o8Q
    public final void LJIIJ(Context context, String appId) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            if (LJI()) {
                ToastUtil.centerToast("游戏进行中");
                return;
            }
            int iLIZ = C1951107dq.LIZ();
            long roomId = value.getRoomId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startXplay, currentLiveScene: ");
            sb.append(iLIZ);
            sb.append(", appId: ");
            sb.append(appId);
            ALogger.i("XplayGlobalService", StringBuilderCache.release(sb));
            ((XplayApi) LiveClient.get().getService(XplayApi.class)).getInteractEntranceItem(appId, iLIZ, roomId).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS80S0201000_30(iLIZ, roomContextLIZLLL, context, 2), 311), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 311));
        }
    }

    public final void LJIILL(String method, JsonObject param, Function1<? super JsonObject, Unit> function1) {
        InterfaceC1467090oAi interfaceC1467090oAi;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        InterfaceC651700PaX interfaceC651700PaXLJIILJJIL = LJIILJJIL();
        if (interfaceC651700PaXLJIILJJIL != null && (interfaceC1467090oAi = (InterfaceC1467090oAi) interfaceC651700PaXLJIILJJIL.getService(InterfaceC1467090oAi.class)) != null) {
            interfaceC1467090oAi.handleAnchorPanelJSBInvoke(method, param, function1);
        }
    }

    public static void LJIILLIIL(long j, long j2, String str, String str2, String str3, String str4) throws JSONException {
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        AnchorGameNetApi anchorGameNetApi = (AnchorGameNetApi) C1458540nwv.LIZ().LIZ(AnchorGameNetApi.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("seq", -1L);
        jSONObject.put("conn_id", j2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("need_stop_xplay", 1);
        jSONObject2.put("xplay_game_id", str3);
        jSONObject2.put("xplay_room_id", str4);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        anchorGameNetApi.sendAppStop(str, str2, j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(145), 311), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(146), 311));
    }
}
