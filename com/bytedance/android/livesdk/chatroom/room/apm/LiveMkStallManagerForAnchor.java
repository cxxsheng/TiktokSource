package com.bytedance.android.livesdk.chatroom.room.apm;

import X.AbstractC2371201HlD;
import X.C04YF;
import X.C07PC;
import X.C1479200oUF;
import X.C1594080rTX;
import X.C274780Aj3;
import X.C279740Ar3;
import X.C919750Zvu;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC935650aLY;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_ANCHOR_DEVICE_RECORD_SCORE;
import com.bytedance.android.live.core.setting.LIVE_COMPONENT_STRATEGY_DETAIL;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.room.apm.ILiveMKAnchorManager;
import com.bytedance.android.live.room.apm.ILiveMkStallManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.livesdk.config.LoadStrategyConfig;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallManager;
import com.bytedance.android.livesdk.performance.playerstall.LivePlayerStallMonitor;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategyConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class LiveMkStallManagerForAnchor extends AbstractC2371201HlD implements ILiveMkStallManager, ILiveMKAnchorManager {
    public static int LJIILL;
    public final IPerformanceManager LIZLLL;
    public long LJ;
    public final LivePlayerStallMonitor LJFF;
    public Integer LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyCommerceLoaded(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyContinueShowStart(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyDirectShowStart(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyFastGiftLoaded(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyFirstFrameReady(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyGiftLoaded(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyPartShowStart(long j, String str) {
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyRoomFragmentCreated(long j, String str) {
    }

    @Override // X.AbstractC2371201HlD
    public final boolean LIZ() {
        return AnchorPerformanceConfig.open();
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void start(long j) {
        if (AnchorPerformanceConfig.open() && !this.LIZ) {
            int i = LJIILL + 1;
            LJIILL = i;
            if (i > 2) {
                LJIILL = 2;
            }
            this.LIZ = true;
            this.LIZIZ.setupPrefDataForStart(j, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("=========start monitor fps roomId=");
            sb.append(j);
            sb.append("============");
            ALogger.i("LiveAnchorStallManager", StringBuilderCache.release(sb));
            this.LIZJ.clear();
            this.LJ = System.currentTimeMillis();
            if (AnchorPerformanceConfig.openStall()) {
                this.LJIIJJI = true;
                String strStopScene = AnchorPerformanceConfig.stopScene();
                Intrinsics.checkNotNullExpressionValue(strStopScene, "stopScene(...)");
                this.LJIILIIL = strStopScene;
                this.LIZLLL.startMonitorFps("mk_stall_anchor");
                this.LJFF.start();
                return;
            }
            this.LJIIJJI = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMkStallManagerForAnchor(IPerformanceManager livePerformanceManager, LivePlayerStallManager livePlayerStallManager) {
        super(livePerformanceManager);
        Intrinsics.checkNotNullParameter(livePerformanceManager, "livePerformanceManager");
        Intrinsics.checkNotNullParameter(livePlayerStallManager, "livePlayerStallManager");
        this.LIZLLL = livePerformanceManager;
        this.LJFF = new LivePlayerStallMonitor(livePlayerStallManager);
        this.LJIILIIL = "";
        this.LJIILJJIL = "take_page";
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyInitRoomStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "0";
        }
        map.put("begin_load_inter_cost", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyOtherWidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("other_s_f_u_e", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP0WidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p0_s_f_u_e", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP1WidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p1_s_f_u_e", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP2WidgetLoadStart(long j, String str) {
        if (LIZJ(j)) {
            return;
        }
        HashMap<String, String> map = this.LIZJ;
        if (str == null) {
            str = "";
        }
        map.put("p2_s_f_u_e", str);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void sendLogIfCollected(long j, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LJIIJJI && !this.LJIIL) {
            this.LJIIL = true;
        } else {
            LIZLLL(j, from);
        }
    }

    public static String LJ(long j, String str) {
        String strValueOf;
        long j2;
        if (str == null) {
            strValueOf = "0";
        } else {
            strValueOf = str;
        }
        if (str == null) {
            j2 = 0;
        } else {
            try {
                j2 = Long.parseLong(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.apm.liv63", "cal5du", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return strValueOf;
            }
        }
        strValueOf = String.valueOf(Math.max(0L, j2 - j));
        Result.m1866constructorimpl(Unit.INSTANCE);
        return strValueOf;
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP1WidgetLoaded(long j, String str) {
        String str2;
        if (LIZJ(j)) {
            return;
        }
        this.LIZJ.put("p1_duration", LJ(this.LJIIIIZZ, str));
        String str3 = this.LIZJ.get("p1_s_f_u_e");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        LJFF(str3, str2, new ALambdaS936S0100000_52(this, 46));
        stop(j, str, "", true, "p1", null);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP2WidgetLoaded(long j, String str) {
        String str2;
        if (LIZJ(j)) {
            return;
        }
        this.LIZJ.put("p2_duration", LJ(this.LJIIIZ, str));
        String str3 = this.LIZJ.get("p2_s_f_u_e");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        LJFF(str3, str2, new ALambdaS936S0100000_52(this, 47));
        stop(j, str, "", true, "p2", null);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyWidgetLoaded(long j, String str) {
        String str2;
        this.LIZJ.put("widget_duration", LJ(this.LJIIJ, str));
        String str3 = this.LIZJ.get("other_s_f_u_e");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        LJFF(str3, str2, new ALambdaS936S0100000_52(this, 48));
        stop(j, str, "", true, "all", null);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void notifyP0WidgetLoaded(long j, String str) {
        String str2;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        LiveMode value;
        String sceneName;
        int iValueOf;
        LiveComponentStrategyConfig liveComponentStrategyConfigCreateFailure;
        int iIntValue;
        LoadStrategyConfig loadStrategyConfig;
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epCl1;
        IDynamicStrategyContext value2;
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        C1594080rTX c1594080rTX;
        if (LIZJ(j)) {
            return;
        }
        try {
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(j, null);
            if (middlewareRoomContextLIZ != null && (interfaceC1702406epCl1 = middlewareRoomContextLIZ.Cl1()) != null && (value2 = interfaceC1702406epCl1.getValue()) != null && (propertyOwnerZK0 = value2.ZK0("live_component_strategy")) != null && (c1594080rTX = propertyOwnerZK0.c) != null) {
                iValueOf = Integer.valueOf(c1594080rTX.LIZIZ(0));
            } else {
                iValueOf = 0;
            }
            this.LJI = iValueOf;
            Map<String, ? extends LiveComponentStrategyConfig> value3 = LIVE_COMPONENT_STRATEGY_DETAIL.INSTANCE.getValue();
            if (value3 == null) {
                liveComponentStrategyConfigCreateFailure = null;
            } else {
                try {
                    liveComponentStrategyConfigCreateFailure = value3.get(String.valueOf(this.LJI));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.apm.liv63", "inlostr3", "java/lang/Throwable", ProfileManager.VERSION);
                    liveComponentStrategyConfigCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(liveComponentStrategyConfigCreateFailure);
                }
            }
            Result.m1866constructorimpl(liveComponentStrategyConfigCreateFailure);
            if (Result.m1872isFailureimpl(liveComponentStrategyConfigCreateFailure)) {
                liveComponentStrategyConfigCreateFailure = null;
            }
            LiveComponentStrategyConfig liveComponentStrategyConfig = (LiveComponentStrategyConfig) liveComponentStrategyConfigCreateFailure;
            if (liveComponentStrategyConfig != null && (loadStrategyConfig = liveComponentStrategyConfig.getLoadStrategyConfig()) != null) {
                long loadP0DelayTime = loadStrategyConfig.getLoadP0DelayTime();
                this.LJII = loadP0DelayTime;
                long loadP1DelayTime = loadP0DelayTime + loadStrategyConfig.getLoadP1DelayTime();
                this.LJIIIIZZ = loadP1DelayTime;
                long loadP2DelayTime = loadP1DelayTime + loadStrategyConfig.getLoadP2DelayTime();
                this.LJIIIZ = loadP2DelayTime;
                this.LJIIJ = loadP2DelayTime + loadStrategyConfig.getLoadOtherDelayTime();
            }
            StringBuilder sb = new StringBuilder("Anchor Load Strategy: ");
            Integer num = this.LJI;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            sb.append(iIntValue);
            sb.append(" => ");
            sb.append(this.LJII);
            sb.append(' ');
            sb.append(this.LJIIIIZZ);
            sb.append(' ');
            sb.append(this.LJIIIZ);
            sb.append(' ');
            sb.append(this.LJIIJ);
            ALogger.i("LiveAnchorStallManager", sb.toString());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.r.apm.liv63", "inlostr3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        this.LIZJ.put("p0_duration", LJ(this.LJII, str));
        String str3 = this.LIZJ.get("p0_s_f_u_e");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        LJFF(str3, str2, new ALambdaS936S0100000_52(this, 45));
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZ = LivePluginProperties.CURRENT_PREVIEW_START_LIVE_BUTTON_CLICK_TIME.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        long jLongValue = jCurrentTimeMillis - lLIZ.longValue();
        if (0 <= jLongValue && jLongValue < 50000) {
            map.put("duration", String.valueOf(jLongValue));
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ2 = C04YF.LIZ(0L, null);
            if (middlewareRoomContextLIZ2 != null && (interfaceC1702306eoYl1 = middlewareRoomContextLIZ2.Yl1()) != null && (value = interfaceC1702306eoYl1.getValue()) != null && (sceneName = value.getSceneName()) != null) {
                map.put(Scene.SCENE_SERVICE, sceneName);
            }
            map.put("stage", "anchor_first_ui_load_time");
            map.put("start_live_page_mode", this.LJIILJJIL);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_perf_monitor", map, new Object[0]);
        }
        stop(j, str, "", true, "p0", null);
    }

    public final void LIZLLL(long j, String str) {
        String str2;
        String string;
        String string2;
        Integer value;
        EnterRoomInfoResult enterRoomInfoResult;
        EnterRoomInfoResult enterRoomInfoResult2;
        String string3;
        this.LIZJ.put("stall_stat_end_from", str);
        this.LIZJ.put("is_continue_room", C279740Ar3.LIZIZ(C1479200oUF.LIZIZ));
        HashMap<String, String> map = this.LIZJ;
        if (LJIILL == 1) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_first_start", str2);
        this.LIZJ.put("load_opt_config", C279740Ar3.LIZIZ(AnchorRoomLoadOptConfig.openOpt()));
        this.LIZJ.put("start_live_page_mode", this.LJIILJJIL);
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(j, null);
        String str3 = "";
        if (middlewareRoomContextLIZ != null) {
            this.LIZJ.put("room_type", LiveMode.convertLiveModeToString(middlewareRoomContextLIZ.getRoom().getValue().getStreamType()));
            try {
                HashMap<String, String> map2 = this.LIZJ;
                Integer num = this.LJI;
                if (num == null || (string3 = num.toString()) == null) {
                    string3 = "";
                }
                map2.put("load_strategy", string3);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.apm.liv63", "acomdandsen", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                this.LIZJ.put("is_weak_net", String.valueOf(C919750Zvu.LIZ()));
                DataCenter value2 = middlewareRoomContextLIZ.yl1().getValue();
                if (value2 != null && (enterRoomInfoResult2 = (EnterRoomInfoResult) value2.get("data_room_enter_info", (String) null)) != null) {
                    this.LIZJ.put("live_scene", String.valueOf(enterRoomInfoResult2.getScene()));
                }
                DataCenter value3 = middlewareRoomContextLIZ.yl1().getValue();
                if (value3 != null && (enterRoomInfoResult = (EnterRoomInfoResult) value3.get("data_room_enter_info", (String) null)) != null) {
                    this.LIZJ.put("live_ui_layout", String.valueOf(enterRoomInfoResult.getUiLayout()));
                }
                this.LIZJ.put("is_portrait", String.valueOf(middlewareRoomContextLIZ.LJJJJZI().getValue().booleanValue()));
                this.LIZJ.put("is_anchor", String.valueOf(middlewareRoomContextLIZ.isAnchor().getValue().booleanValue()));
                this.LIZJ.put("live_mode", LiveMode.convertLiveModeToString(middlewareRoomContextLIZ.Yl1().getValue()));
                HashMap<String, String> map3 = this.LIZJ;
                LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR liveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR = LiveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR.INSTANCE;
                if (liveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR == null || (value = liveConfigSettingKeysCollection$LIVE_MODEL_RATE_ANCHOR.getValue()) == null || (string = value.toString()) == null) {
                    string = "2";
                }
                map3.put("device_rate", string);
                HashMap<String, String> map4 = this.LIZJ;
                Float value4 = LIVE_ANCHOR_DEVICE_RECORD_SCORE.INSTANCE.getValue();
                if (value4 == null || (string2 = value4.toString()) == null) {
                    string2 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                map4.put("device_count", string2);
                this.LIZJ.put("is_game_live", String.valueOf(middlewareRoomContextLIZ.getRoom().getValue().isGameRoom()));
                this.LIZJ.put("game_tag_id", middlewareRoomContextLIZ.getRoom().getValue().getGameTagId().toString());
                this.LIZJ.put("can_init_paid", String.valueOf(C07PC.LIZIZ(middlewareRoomContextLIZ.getRoom().getValue())));
                this.LIZJ.put("paid_scope_duration", String.valueOf(C07PC.LIZLLL));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.r.apm.liv63", "acomdandsen", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null && filter.getMap() != null) {
            if (filter.getMap().containsKey("enter_from_merge")) {
                HashMap<String, String> map5 = this.LIZJ;
                String str4 = filter.getMap().get("enter_from_merge");
                if (str4 == null) {
                    str4 = "";
                }
                map5.put("enter_from_merge", str4);
            }
            if (filter.getMap().containsKey("enter_method")) {
                HashMap<String, String> map6 = this.LIZJ;
                String str5 = filter.getMap().get("enter_method");
                if (str5 == null) {
                    str5 = "";
                }
                map6.put("enter_method", str5);
            }
            if (filter.getMap().containsKey("action_type")) {
                HashMap<String, String> map7 = this.LIZJ;
                String str6 = filter.getMap().get("action_type");
                if (str6 != null) {
                    str3 = str6;
                }
                map7.put("action_type", str3);
            }
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_inter_load_performance", this.LIZJ, new Object[0]);
        this.LIZ = false;
    }

    public final void LJFF(String str, String str2, Function1<? super String, Unit> function1) {
        Long longOrNull;
        if (str == null) {
            longOrNull = null;
        } else {
            try {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.apm.liv63", "gdifdu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        if (longOrNull != null && longOrNull2 != null && longOrNull.longValue() <= longOrNull2.longValue()) {
            function1.invoke(String.valueOf(longOrNull2.longValue() - longOrNull.longValue()));
            Result.m1866constructorimpl(Unit.INSTANCE);
        }
    }

    @Override // com.bytedance.android.live.room.apm.ILiveMkStallManager
    public final void stop(final long j, String str, String str2, boolean z, final String from, Function0<Unit> function0) {
        boolean z2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (AnchorPerformanceConfig.open() && this.LJIIJJI && !Intrinsics.areEqual(this.LJIILIIL, "")) {
            if (!this.LIZ) {
                ALogger.i("LiveAnchorStallManager", "is not Monitoring");
                return;
            }
            if (from.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && !Intrinsics.areEqual(from, "destroy")) {
                if (!Intrinsics.areEqual(from, this.LJIILIIL)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(from);
                    sb.append(" is not target scene.");
                    ALogger.i("LiveAnchorStallManager", StringBuilderCache.release(sb));
                    return;
                }
                this.LJIILIIL = "";
                ALogger.i("LiveAnchorStallManager", "stopMonitorFps");
                this.LIZLLL.stopMonitorFps("mk_stall_anchor", new InterfaceC935650aLY() { // from class: com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManagerForAnchor.stop.1
                    @Override // X.InterfaceC935650aLY
                    public final void LIZ(int i, long j2, long j3) {
                    }

                    @Override // X.InterfaceC935650aLY
                    public final void LIZIZ(double d, JSONObject jSONObject) {
                        ALogger.i("LiveAnchorStallManager", "onFpsReady");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        LiveMkStallManagerForAnchor liveMkStallManagerForAnchor = LiveMkStallManagerForAnchor.this;
                        final long j2 = jCurrentTimeMillis - liveMkStallManagerForAnchor.LJ;
                        liveMkStallManagerForAnchor.LIZIZ.setupPrefDataForStop(d, jSONObject, liveMkStallManagerForAnchor.LJFF.stop(), j2);
                        final LiveMkStallManagerForAnchor liveMkStallManagerForAnchor2 = LiveMkStallManagerForAnchor.this;
                        final long j3 = j;
                        final String str3 = from;
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.chatroom.room.apm.LiveMkStallManagerForAnchor$stop$1$onFpsReady$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                LiveMkStallManagerForAnchor liveMkStallManagerForAnchor3 = liveMkStallManagerForAnchor2;
                                long j4 = j2;
                                liveMkStallManagerForAnchor3.getClass();
                                if (AbstractC2371201HlD.LIZIZ(liveMkStallManagerForAnchor3)) {
                                    liveMkStallManagerForAnchor3.LIZJ.put("stall_duration", String.valueOf(j4));
                                    liveMkStallManagerForAnchor3.LIZIZ.setupReportParams(liveMkStallManagerForAnchor3.LIZJ);
                                    liveMkStallManagerForAnchor3.LIZIZ.resetStreamType();
                                }
                                LiveMkStallManagerForAnchor liveMkStallManagerForAnchor4 = liveMkStallManagerForAnchor2;
                                if (liveMkStallManagerForAnchor4.LJIIL) {
                                    liveMkStallManagerForAnchor4.LIZLLL(j3, str3);
                                } else {
                                    liveMkStallManagerForAnchor4.LJIIL = true;
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                });
                this.LIZLLL.releaseFpsMonitor("mk_stall_anchor");
                return;
            }
            ALogger.i("LiveAnchorStallManager", "force stop, not report.");
            this.LIZLLL.stopMonitorFps("mk_stall_anchor", null);
            this.LIZLLL.releaseFpsMonitor("mk_stall_anchor");
            this.LIZ = false;
        }
    }
}
