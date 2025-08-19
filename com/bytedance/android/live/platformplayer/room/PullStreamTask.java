package com.bytedance.android.live.platformplayer.room;

import X.AbstractC904960ZVj;
import X.AbstractC919760Zvv;
import X.C078C;
import X.C0ZLU;
import X.C0ZP4;
import X.C0ZV2;
import X.C855503Fu;
import X.C903590ZQc;
import X.C904920ZVf;
import X.C931440aEl;
import X.InterfaceC919800Zvz;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.utils.ab.PlayerTextureRenderConfigHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.model.LiveUnifyBoxConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class PullStreamTask extends IPullStreamTask {
    public final AbstractC904960ZVj b;
    public final C903590ZQc c;
    public boolean d;
    public String e;
    public final Lazy f;
    public Disposable g;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "PullStreamTask";
    }

    public final int LJ() {
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService == null) {
            return 0;
        }
        LiveData factor = iStrategyService.getFactor("vr_stream_downgrade_level", (String) 0, false, true);
        LifecycleOwner lifecycleOwnerLJ = this.b.LJ();
        if (lifecycleOwnerLJ != null) {
            if (factor == null) {
                return 0;
            }
            factor.observe(lifecycleOwnerLJ, new C855503Fu(new ALambdaS906S0100000_22(this, 94)));
        } else if (factor == null) {
            return 0;
        }
        Integer num = (Integer) factor.getValue();
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int LIZIZ() {
        ILivePlayerClient playerClient = RoomBaseSessionExtKt.getPlayerClient(this.b);
        if (playerClient != null && (playerClient.extraRenderController().isEnable() || playerClient.gameExtraRenderController().isEnable() || playerClient.multiRenderController().isEnable())) {
            return 1;
        }
        if ((RoomBaseSessionExtKt.getHasSharePlayer(this.b) && !PlayerTextureRenderConfigHelper.INSTANCE.canDisableInShared()) || 1 == 0 || (!this.b.LIZ() && !PlayerTextureRenderConfigHelper.canDisableInnerNormal())) {
            return 0;
        }
        return 2;
    }

    public final C904920ZVf LIZJ() {
        int iIntValue;
        LiveData factor$default;
        Integer num;
        LiveData factor$default2;
        Integer num2;
        if (((LiveUnifyBoxConfig) this.f.getValue()).getSrMove()) {
            return null;
        }
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        int iIntValue2 = 0;
        if (iStrategyService != null && (factor$default2 = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "sr_scale_init_value", 0, false, false, 8, null)) != null && (num2 = (Integer) factor$default2.getValue()) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        IStrategyService iStrategyService2 = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService2 != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService2, "sr_scale_start_value", 0, true, false, 8, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue2 = num.intValue();
        }
        if (iIntValue <= 0 && iIntValue2 <= 0) {
            return null;
        }
        C904920ZVf c904920ZVf = new C904920ZVf();
        c904920ZVf.LIZ = iIntValue;
        c904920ZVf.LIZIZ = iIntValue2;
        return c904920ZVf;
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        boolean z;
        String str;
        boolean z2;
        HashMap map = new HashMap();
        map.put("room_id", Long.valueOf(this.b.LJIIL));
        map.put("stream_type", this.b.LJIILLIIL);
        map.put("use_new_stream_data", Boolean.valueOf(this.d));
        map.put("share_player", Boolean.valueOf(RoomBaseSessionExtKt.getHasSharePlayer(this.b)));
        if (this.b.LJII() == 1) {
            z = true;
        } else {
            z = false;
        }
        map.put("screen_orientation", Boolean.valueOf(z));
        map.put("in_pk_mode", Boolean.valueOf(this.b.LJJLIIIJ));
        LiveRequest liveRequest = this.b.LJJJJI;
        if (liveRequest == null || (str = liveRequest.LIZIZ) == null) {
            str = "";
        }
        map.put("resolution_key", str);
        LiveRequest liveRequest2 = this.b.LJJJJI;
        if (liveRequest2 != null) {
            z2 = liveRequest2.LJIIIZ;
        } else {
            z2 = false;
        }
        map.put("mute", Boolean.valueOf(z2));
        if (this.e.length() > 0) {
            map.put("error_status", this.e);
        }
        return map;
    }

    public PullStreamTask(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.b = session;
        this.c = new C903590ZQc(session);
        this.e = "";
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(399));
    }

    public static VideoEffectInitConfigBuilder LIZLLL(ILivePlayerClient iLivePlayerClient) {
        ILivePlatformPlayerService iLivePlatformPlayerService;
        VrEffectDownloader vrEffectDownloaderQ;
        if (C0ZLU.LIZ.getValue().booleanValue() || iLivePlayerClient == null || (iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class)) == null || (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) == null) {
            return null;
        }
        return vrEffectDownloaderQ.LJ(iLivePlayerClient);
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(final Map<String, ? extends Object> extra) {
        boolean z;
        final boolean zBooleanValue;
        final boolean zBooleanValue2;
        String str;
        Boolean bool;
        boolean z2;
        boolean z3;
        IPlayerLogger iPlayerLoggerLogger;
        IPlayerLogger iPlayerLoggerLogger2;
        StreamUrl streamUrl;
        Boolean bool2;
        Boolean bool3;
        AbstractC904960ZVj abstractC904960ZVj;
        C078C c078c;
        ILivePlayerClient playerClient;
        C0ZP4 c0zp4H;
        C078C c078c2;
        C078C c078c3;
        ILivePlayerClient playerClient2;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (PerformanceTestSettings.TEST_DISABLE_LIVE_PLAYER.getValue().booleanValue()) {
            return;
        }
        ILivePlayerClient playerClient3 = RoomBaseSessionExtKt.getPlayerClient(this.b);
        if (playerClient3 != null) {
            playerClient3.setStopBarrier(false);
        }
        if (!LivePlatformPlayerManager.getModularizationConfig().getEnableV1() && (playerClient2 = RoomBaseSessionExtKt.getPlayerClient(this.b)) != null) {
            LivePlayerScene.LIZ.getClass();
            playerClient2.setUseScene(LivePlayerScene.LIZIZ);
        }
        AbstractC904960ZVj abstractC904960ZVj2 = this.b;
        boolean zBooleanValue3 = true;
        if (abstractC904960ZVj2 != null && (c078c3 = abstractC904960ZVj2.LJJIIJZLJL) != null && c078c3.Yb()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (abstractC904960ZVj = this.b) != null && (c078c = abstractC904960ZVj.LJJIIJZLJL) != null && c078c.H() != null && (playerClient = RoomBaseSessionExtKt.getPlayerClient(this.b)) != null) {
            AbstractC904960ZVj abstractC904960ZVj3 = this.b;
            if (abstractC904960ZVj3 == null || (c078c2 = abstractC904960ZVj3.LJJIIJZLJL) == null || (c0zp4H = c078c2.H()) == null) {
                LivePlayerScene.LIZ.getClass();
                c0zp4H = LivePlayerScene.LIZIZ;
            }
            playerClient.setUseScene(c0zp4H);
        }
        String str2 = "";
        this.e = "";
        Object obj = extra.get("key_pre_pull");
        if ((obj instanceof Boolean) && (bool3 = (Boolean) obj) != null) {
            zBooleanValue = bool3.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Object obj2 = extra.get("key_pull_in_background");
        if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (zBooleanValue) {
            this.b.LJ.LJI.setValue(Boolean.TRUE);
            this.b.LJ.LJJIII.setValue(Boolean.FALSE);
            ILivePlayerClient playerClient4 = RoomBaseSessionExtKt.getPlayerClient(this.b);
            if (playerClient4 != null) {
                playerClient4.mute("PullStreamTask.processV2");
            }
        }
        StreamUrl streamUrl2 = this.c.LIZ.LJJJJZ;
        if (streamUrl2 != null && streamUrl2.isCompoundScene()) {
            StreamUrl streamUrl3 = this.c.LIZ.LJJJJZ;
            if (streamUrl3 != null && streamUrl3.getCompoundSceneType() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || ((streamUrl = this.c.LIZ.LJJJJZ) != null && streamUrl.getCompoundSceneType() == 3)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (zBooleanValue && !z3) {
                ILivePlayerClient playerClient5 = RoomBaseSessionExtKt.getPlayerClient(this.b);
                if (playerClient5 != null && (iPlayerLoggerLogger2 = playerClient5.logger()) != null) {
                    iPlayerLoggerLogger2.logExtraRender("extra render room jump pre pull stream task ");
                    return;
                }
                return;
            }
            if (this.b.LJI() == null && !z3) {
                ILivePlayerClient playerClient6 = RoomBaseSessionExtKt.getPlayerClient(this.b);
                if (playerClient6 != null && (iPlayerLoggerLogger = playerClient6.logger()) != null) {
                    iPlayerLoggerLogger.logExtraRender("jump pull stream task : extra render room with room info is null! ");
                    return;
                }
                return;
            }
            ILivePlayerClient playerClient7 = RoomBaseSessionExtKt.getPlayerClient(this.b);
            if (playerClient7 != null && !playerClient7.gameExtraRenderController().isEnable() && !playerClient7.extraRenderController().isEnable() && !playerClient7.multiRenderController().isEnable()) {
                if (z3) {
                    this.b.LJJJJLL = true;
                } else {
                    ILivePlayerClient playerClient8 = RoomBaseSessionExtKt.getPlayerClient(this.b);
                    if (playerClient8 != null) {
                        playerClient8.release();
                    }
                    this.b.LJ.LJJIII.setValue(Boolean.FALSE);
                }
            }
            C903590ZQc c903590ZQc = this.c;
            Room roomLJI = c903590ZQc.LIZ.LJI();
            AbstractC904960ZVj abstractC904960ZVj4 = c903590ZQc.LIZ;
            StreamUrl streamUrl4 = abstractC904960ZVj4.LJJJJZ;
            ILivePlayerClient playerClient9 = RoomBaseSessionExtKt.getPlayerClient(abstractC904960ZVj4);
            StreamUrl streamUrl5 = c903590ZQc.LIZ.LJJJJZ;
            if ((streamUrl5 == null || streamUrl5.getCompoundSceneType() != 3) && playerClient9 != null) {
                try {
                    StreamUrl streamUrl6 = c903590ZQc.LIZ.LJJJJZ;
                    if (streamUrl6 != null && streamUrl6.getCompoundSceneType() == 1) {
                        C903590ZQc.LIZJ(roomLJI, streamUrl4, playerClient9);
                    } else {
                        C903590ZQc.LIZIZ(c903590ZQc, roomLJI, streamUrl4, playerClient9);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.ext7.pla104", "ostpulstr1", "java/lang/Exception", ProfileManager.VERSION);
                    IPlayerLogger iPlayerLoggerLogger3 = playerClient9.logger();
                    if (iPlayerLoggerLogger3 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PlayerExtraRenderTask onStartPullStream error! ");
                        sb.append(e.getMessage());
                        iPlayerLoggerLogger3.logExtraRender(StringBuilderCache.release(sb));
                    }
                }
            }
        }
        AbstractC904960ZVj abstractC904960ZVj5 = this.b;
        if (abstractC904960ZVj5.LJIIJJI && (zBooleanValue || abstractC904960ZVj5.LJI() == null)) {
            ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", "jump pull stream task for paid room, prePull=" + zBooleanValue + ", room=" + this.b.LJI());
            return;
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn() && !new SSettingKey<Boolean>() { // from class: X.0ZVD
            {
                Boolean bool4 = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return;
        }
        C0ZV2 c0zv2 = C0ZV2.LIZ;
        if (c0zv2.getValue().LIZ().LIZIZ() == 1) {
            final Ref.LongRef longRef = new Ref.LongRef();
            long jLIZ = (long) (c0zv2.getValue().LIZ().LIZ() * 1000);
            longRef.element = jLIZ;
            long jMin = Math.min(jLIZ, 2000L);
            longRef.element = jMin;
            UtilityKotlinExtentionsKt.LJIIZILJ(jMin, false, false, new Function0<Unit>() { // from class: com.bytedance.android.live.platformplayer.room.PullStreamTask$processV2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    boolean zBooleanValue4;
                    String str3;
                    Boolean bool4;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delay duration = ");
                    sb2.append(longRef.element);
                    ALogger.i("PullStreamDelay", StringBuilderCache.release(sb2));
                    PullStreamTask pullStreamTask = this;
                    boolean z4 = zBooleanValue;
                    boolean z5 = zBooleanValue2;
                    Object obj3 = extra.get("key_need_set_as_current_player");
                    if ((obj3 instanceof Boolean) && (bool4 = (Boolean) obj3) != null) {
                        zBooleanValue4 = bool4.booleanValue();
                    } else {
                        zBooleanValue4 = true;
                    }
                    Object obj4 = extra.get("trigger_type");
                    if (!(obj4 instanceof String) || (str3 = (String) obj4) == null) {
                        str3 = "";
                    }
                    pullStreamTask.LJI(str3, z4, z5, zBooleanValue4);
                    return Unit.INSTANCE;
                }
            });
        } else {
            Object obj3 = extra.get("key_need_set_as_current_player");
            if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
                zBooleanValue3 = bool.booleanValue();
            }
            Object obj4 = extra.get("trigger_type");
            if ((obj4 instanceof String) && (str = (String) obj4) != null) {
                str2 = str;
            }
            LJI(str2, zBooleanValue, zBooleanValue2, zBooleanValue3);
        }
        C931440aEl.LIZIZ();
    }

    public final void LJI(String str, boolean z, boolean z2, boolean z3) {
        Class<? extends AbstractC919760Zvv> roomTaskClass;
        InterfaceC919800Zvz taskGraphV2;
        String str2;
        boolean z4;
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        if (abstractC904960ZVj.LJJLIIIJILLIZJL) {
            this.e = "media_room_ending";
            return;
        }
        try {
            String str3 = abstractC904960ZVj.LJJJJL;
            if ((str3 == null || StringsKt__StringsKt.isBlank(str3)) && ((str2 = abstractC904960ZVj.LJJJLZIJ) == null || StringsKt__StringsKt.isBlank(str2))) {
                z4 = false;
            } else {
                z4 = true;
            }
            this.d = z4;
            if (z4) {
                LJFF(str, z, false, z2, z3);
                return;
            }
            String str4 = abstractC904960ZVj.LJJJLIIL;
            if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
                LJFF(str, z, true, z2, z3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.r.pul4", "stpulstr1", "java/lang/Exception", ProfileManager.VERSION);
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (roomTaskClass = iRoomModuleService.getRoomTaskClass(3)) != null && (taskGraphV2 = getTaskGraphV2()) != null) {
                RoomError roomError = new RoomError(-1);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                roomError.LIZJ = message;
                roomError.LJ = EndReason.PLAYER_ERROR.INSTANCE;
                taskGraphV2.LIZ(roomTaskClass, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play_error_");
            sb.append(e);
            this.e = StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual("room_enter", r14) != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x058c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r14, boolean r15, boolean r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 1531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.platformplayer.room.PullStreamTask.LJFF(java.lang.String, boolean, boolean, boolean, boolean):void");
    }
}
