package com.bytedance.android.live.broadcastgame.opengame.sonicgame;

import X.AbstractC1476610oQ4;
import X.C04YG;
import X.C1460310nzm;
import X.C1463590o54;
import X.C1465310o7q;
import X.C1465560o8F;
import X.C1466600o9v;
import X.C1467150oAo;
import X.C1474650oMu;
import X.C1474780oN7;
import X.C1474790oN8;
import X.C1475170oNk;
import X.C1476390oPi;
import X.C1476410oPk;
import X.C1476530oPw;
import X.C1476630oQ6;
import X.C1486650ogG;
import X.C1521290pa8;
import X.C442650HHg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1465460o85;
import X.InterfaceC1466620o9x;
import X.InterfaceC1466640o9z;
import X.InterfaceC1467300oB3;
import X.InterfaceC1474600oMp;
import X.InterfaceC1476330oPc;
import X.InterfaceC1476480oPr;
import X.InterfaceC1476490oPs;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.opengame.panel.FullScreenOpenPanel;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker.GameFpsMonitor;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.checker.PerformanceChecker;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher;
import com.bytedance.bdp.live.livecontainer.base.schema.LiveSchemaInfo;
import com.bytedance.bdp.live.livecontainer.sonicgame.ISonicGameStatusListener;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicPluginLauncher;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicPluginStartParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class SonicGamePlugin extends LiveBasePluginWithPanel implements InterfaceC1466640o9z {
    public volatile C1467150oAo A;
    public volatile boolean B;
    public volatile String C;
    public long D;
    public long E;
    public C1474780oN7 F;
    public final boolean G;
    public final Lazy H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final SonicGamePlugin$liveLifeCycle$1 f5724J;
    public InterfaceC1476330oPc K;
    public final PluginContext q;
    public final Lazy r;
    public ILivePluginInstance s;

    /* renamed from: t, reason: collision with root package name */
    public String f5725t;
    public SonicState u;
    public final C1476410oPk v;
    public final String w;
    public final String x;
    public final String y;
    public final List<Class> z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SonicState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SonicState[] $VALUES;
        public static final SonicState DESTROY;
        public static final SonicState PAUSE;
        public static final SonicState RESUME;

        public static EnumEntries<SonicState> getEntries() {
            return $ENTRIES;
        }

        public static SonicState[] values() {
            return (SonicState[]) $VALUES.clone();
        }

        static {
            SonicState sonicState = new SonicState("RESUME", 0);
            RESUME = sonicState;
            SonicState sonicState2 = new SonicState("PAUSE", 1);
            PAUSE = sonicState2;
            SonicState sonicState3 = new SonicState("DESTROY", 2);
            DESTROY = sonicState3;
            SonicState[] sonicStateArr = {sonicState, sonicState2, sonicState3};
            $VALUES = sonicStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sonicStateArr);
        }

        public static SonicState valueOf(String str) {
            return (SonicState) Enum.valueOf(SonicState.class, str);
        }

        public SonicState(String str, int i) {
        }
    }

    @Override // X.InterfaceC1466640o9z
    public final void LJIIIIZZ() {
        InterfaceC1466640o9z interfaceC1466640o9zLJIJ = LJIJ();
        if (interfaceC1466640o9zLJIJ != null) {
            interfaceC1466640o9zLJIJ.LJIIIIZZ();
        }
    }

    public final ILivePluginInstanceLauncher<SonicPluginStartParams, ISonicGameStatusListener> LJIJI() {
        return (ILivePluginInstanceLauncher) this.r.getValue();
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel
    public final boolean LJIILJJIL() {
        if (C1460310nzm.LIZ.getValue().LIZIZ() != 2) {
            return true;
        }
        return false;
    }

    public final boolean LJIL() {
        PluginContext pluginContext = this.q;
        if (pluginContext.getCurrentGameCastStrategy(pluginContext.isChatroomGameCastEnabled()) == GameCastStrategy.VIDEO_CHATROOM && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1466740oA9
    public final void LIZIZ() {
        C1465310o7q.LJFF("SonicGamePlugin", "on panel real show");
        LJIIZILJ(SonicState.RESUME, false);
        if (LJIL()) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramShow();
        }
    }

    @Override // X.InterfaceC1466740oA9
    public final void LIZJ() {
        C1465310o7q.LJFF("SonicGamePlugin", "on panel real hide");
        if (LJJI()) {
            C1465310o7q.LJFF("SonicGamePlugin", "transfer sonic state to pause");
            LJIIZILJ(SonicState.PAUSE, false);
        }
        if (LJIL()) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramHide();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin$getGameCastAbility$1$1] */
    public final InterfaceC1466640o9z LJIJ() {
        C1467150oAo c1467150oAo;
        if (this.A != null) {
            return this.A;
        }
        if (LJIJI() != null) {
            c1467150oAo = new C1467150oAo(this.q, LJIJI(), new InterfaceC1467300oB3() { // from class: com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin$getGameCastAbility$1$1
                @Override // X.InterfaceC1467300oB3
                public final void onFrameAvailable() {
                }

                @Override // X.InterfaceC1467300oB3
                public final void LIZJ() {
                    this.LIZ.LJJ(false, true);
                    SonicGamePlugin sonicGamePlugin = this.LIZ;
                    sonicGamePlugin.LJIILLIIL(null, new ALambdaS914S0100000_30(sonicGamePlugin, 646));
                    ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).setGameCasting(false);
                }

                @Override // X.InterfaceC1467300oB3
                public final void LIZ(IInputVideoStream stream) {
                    Intrinsics.checkNotNullParameter(stream, "stream");
                }

                @Override // X.InterfaceC1467300oB3
                public final void LIZIZ(Bitmap snapshot) {
                    Intrinsics.checkNotNullParameter(snapshot, "snapshot");
                    this.LIZ.LJJ(true, true);
                    SonicGamePlugin sonicGamePlugin = this.LIZ;
                    sonicGamePlugin.LJIILLIIL(null, new ALambdaS503S0200000_30(sonicGamePlugin, snapshot, 71));
                    ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).setGameCasting(true);
                }
            });
        } else {
            c1467150oAo = null;
        }
        this.A = c1467150oAo;
        return this.A;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.AbstractC1476310oPa, X.InterfaceC1465410o80
    public final void onHide() {
        this.D += System.currentTimeMillis() - this.E;
        if (C1476530oPw.LIZ.getValue().LIZ()) {
            LJIILLIIL(null, new ALambdaS914S0100000_30(this, 645));
        }
        super.onHide();
        if (LJJI()) {
            C1465310o7q.LJFF("SonicGamePlugin", "transfer sonic state to pause");
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel
    public final InterfaceC1476490oPs LJIIJJI() {
        C1465310o7q.LJFF("SonicGamePlugin", "create panel factory, can switch screen: ", Boolean.valueOf(((BootInfoService) this.q.getService(BootInfoService.class)).LIZ()));
        int iLIZIZ = C1460310nzm.LIZ.getValue().LIZIZ();
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                return new AbstractC1476610oQ4() { // from class: com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin$provideFactory$2
                    @Override // X.AbstractC1476610oQ4
                    public final Function0<InterfaceC1476330oPc> LIZLLL() {
                        return new ALambdaS861S0100000_30(this.LIZIZ, 408);
                    }
                };
            }
            if (((BootInfoService) this.q.getService(BootInfoService.class)).LIZ()) {
                return new C1476630oQ6(this);
            }
            return new AbstractC1476610oQ4() { // from class: com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin$provideFactory$2
                @Override // X.AbstractC1476610oQ4
                public final Function0<InterfaceC1476330oPc> LIZLLL() {
                    return new ALambdaS861S0100000_30(this.LIZIZ, 408);
                }
            };
        }
        return new C1476630oQ6(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
        /*
            r9 = this;
            r7 = 1
            java.lang.Object[] r1 = new java.lang.Object[r7]
            r8 = 0
            java.lang.String r0 = "init sonic context"
            r1[r8] = r0
            java.lang.String r6 = "SonicGamePlugin"
            X.C1465310o7q.LJFF(r6, r1)
            com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r1 = r9.q
            java.lang.String r0 = "game_config"
            java.lang.Object r1 = r1.getArgument(r0)
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            r5 = 0
            if (r1 == 0) goto L2a
            java.lang.String r0 = "liveOpenConfig"
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: org.json.JSONException -> L36
            if (r1 == 0) goto L2a
            java.lang.String r0 = "panelMoreBtnColor"
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r0)     // Catch: org.json.JSONException -> L36
            if (r2 != 0) goto L2c
        L2a:
            java.lang.String r2 = ""
        L2c:
            kotlin.jvm.internal.ALambdaS81S1000000_30 r1 = new kotlin.jvm.internal.ALambdaS81S1000000_30     // Catch: org.json.JSONException -> L36
            r0 = 6
            r1.<init>(r2, r0)     // Catch: org.json.JSONException -> L36
            r9.LJIILLIIL(r5, r1)     // Catch: org.json.JSONException -> L36
            goto L4e
        L36:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.bro2.ope.son1.son3"
            java.lang.String r2 = "inson2con5"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "parse button color fail, error: "
            r1[r8] = r0
            r1[r7] = r4
            X.C1465310o7q.LJFF(r6, r1)
        L4e:
            kotlin.jvm.internal.ALambdaS914S0100000_30 r1 = new kotlin.jvm.internal.ALambdaS914S0100000_30
            r0 = 648(0x288, float:9.08E-43)
            r1.<init>(r9, r0)
            r9.LJIILLIIL(r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin.LJIJJLI():void");
    }

    public final boolean LJJI() {
        C1465560o8F c1465560o8FLIZJ;
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        if (!new SSettingKey<Boolean>() { // from class: X.0Om0
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && (c1465560o8FLIZJ = ((BootInfoService) this.q.getService(BootInfoService.class)).LIZJ()) != null && (c1466600o9v = c1465560o8FLIZJ.LIZIZ) != null && (list = c1466600o9v.LIZ) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual("openCloudGame", ((C1475170oNk) it.next()).LIZ)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.InterfaceC1465410o80
    public final void onStart() {
        super.onStart();
        C1465310o7q.LJFF("SonicGamePlugin", "on lifecycle: onStart");
        C1465310o7q.LJFF("SonicGamePlugin", "inject open api");
        InterfaceC1476480oPr interfaceC1476480oPr = this.e;
        if (interfaceC1476480oPr != null) {
            interfaceC1476480oPr.LIZ(this.v, new C1474650oMu(this.q.getPluginInfo().LIZIZ, this.q.getRoomId(), this.q.getContext(), this.d, this.q.getPluginInfo().LIZ, this.q.getPluginInfo().LIZIZ(this.f)));
        }
        if (this.G) {
            C1474780oN7 c1474780oN7 = this.F;
            if (c1474780oN7 != null) {
                c1474780oN7.LIZJ.clear();
                MainThreadPostUtils.LIZLLL(c1474780oN7.LIZLLL);
            }
            C1474780oN7 c1474780oN72 = new C1474780oN7(this.q);
            ((InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class)).P0(c1474780oN72.LIZ.getPluginInfo().LIZIZ, c1474780oN72.LIZ.getRoomId(), new C1474790oN8(c1474780oN72));
            this.F = c1474780oN72;
        }
        C442650HHg.LIZ().registerActivityLifecycleCallbacks(this.f5724J);
        LJIJJLI();
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.InterfaceC1465410o80
    public final void onStop() {
        SonicPluginLauncher sonicPluginLauncher;
        LIZ(false);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramStop();
        }
        MainThreadPostUtils.LIZLLL(((GameFpsMonitor) ((PerformanceChecker) this.H.getValue()).LIZJ.getValue()).LJFF);
        this.q.setPanelContext(null);
        C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this.f5724J);
        this.K = null;
        super.onStop();
        C1474780oN7 c1474780oN7 = this.F;
        if (c1474780oN7 != null) {
            c1474780oN7.LIZJ.clear();
            MainThreadPostUtils.LIZLLL(c1474780oN7.LIZLLL);
        }
        this.F = null;
        C1465310o7q.LJFF("SonicGamePlugin", "transfer sonic state to destroy");
        LJIIZILJ(SonicState.DESTROY, false);
        C1521290pa8 c1521290pa8 = this.v.LIZ;
        ILivePluginInstance iLivePluginInstance = c1521290pa8.LIZIZ;
        if (iLivePluginInstance != null) {
            iLivePluginInstance.removeJsMessageHandler(c1521290pa8);
        }
        c1521290pa8.LIZJ.release();
        c1521290pa8.LIZIZ = null;
        if (new SSettingKey<Boolean>() { // from class: X.0Oon
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ILivePluginInstanceLauncher<SonicPluginStartParams, ISonicGameStatusListener> iLivePluginInstanceLauncherLJIJI = LJIJI();
            if ((iLivePluginInstanceLauncherLJIJI instanceof SonicPluginLauncher) && (sonicPluginLauncher = (SonicPluginLauncher) iLivePluginInstanceLauncherLJIJI) != null) {
                sonicPluginLauncher.tryCleanAppInstance();
            }
        }
    }

    @Override // X.InterfaceC1466640o9z
    public final void LIZ(boolean z) {
        InterfaceC1466640o9z interfaceC1466640o9zLJIJ = LJIJ();
        if (interfaceC1466640o9zLJIJ != null) {
            ((C1467150oAo) interfaceC1466640o9zLJIJ).LIZ(z);
        }
        this.A = null;
    }

    @Override // X.InterfaceC1466640o9z
    public final void LJII(boolean z) {
        InterfaceC1466640o9z interfaceC1466640o9zLJIJ = LJIJ();
        if (interfaceC1466640o9zLJIJ != null) {
            interfaceC1466640o9zLJIJ.LJII(z);
        }
    }

    public final void LJIJJ(Function1<? super PanelType, Unit> function1) {
        LJIILLIIL(null, new ALambdaS914S0100000_30(function1, (Function1<? super C1463590o54, Unit>) 647));
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel, X.InterfaceC1465410o80
    public final void onShow(Map<String, String> map) {
        this.E = System.currentTimeMillis();
        super.onShow(map);
        LJIILLIIL(new ALambdaS555S0200000_30(this, (SonicGamePlugin) map, (Map<String, String>) 48), AFLambdaS388S0000000_30.get$arr$(134));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin$liveLifeCycle$1] */
    public SonicGamePlugin(PluginContext pluginContext) {
        boolean z;
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.q = pluginContext;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 407));
        this.v = new C1476410oPk(pluginContext.getContext());
        this.w = "com.bytedance.android.ttlivesdk.live.LiveBgBroadcastActivity";
        this.x = "com.ss.android.ugc.aweme.live.LiveBgBroadcastActivity";
        this.y = "com.bytedance.android.livesdkproxy.activity.LiveBgBroadcastActivity";
        this.z = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getAllLiveActivity();
        this.C = "sonic_game_load_unknown";
        if (pluginContext.getPluginInfo().LIZLLL(this.f) == 5) {
            z = true;
        } else {
            z = false;
        }
        this.G = z;
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 406));
        this.f5724J = new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin$liveLifeCycle$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!(activity instanceof FullScreenOpenPanel)) {
                    if (!Intrinsics.areEqual(activity.getClass().getName(), this.a.w) && !Intrinsics.areEqual(activity.getClass().getName(), this.a.x) && !Intrinsics.areEqual(activity.getClass().getName(), this.a.y)) {
                        List<Class> list = this.a.z;
                        Intrinsics.checkNotNullExpressionValue(list, "access$getAllLiveAty$p(...)");
                        for (Object obj : list) {
                            if (((Class) obj).isInstance(activity)) {
                                if (obj == null) {
                                    return;
                                }
                            }
                        }
                        return;
                    }
                    UtilityKotlinExtentionsKt.LJIIZILJ(500L, false, false, new ALambdaS555S0200000_30(this.a, activity, 47));
                }
            }
        };
    }

    @Override // com.bytedance.android.live.broadcastgame.opengame.runtime.LiveBasePluginWithPanel
    public final void LJIILL(InterfaceC1476330oPc panel) {
        FullScreenOpenPanel fullScreenOpenPanel;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Intrinsics.checkNotNullParameter(panel, "panel");
        C1465310o7q.LJFF("SonicGamePlugin", "on panel create");
        this.q.setPanelContext(panel);
        this.K = panel;
        String userId = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.q.getDataCenter(), 0L, 2);
        String ownerUserIdString = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        }
        InterfaceC1476330oPc interfaceC1476330oPc = this.K;
        if ((interfaceC1476330oPc instanceof FullScreenOpenPanel) && (fullScreenOpenPanel = (FullScreenOpenPanel) interfaceC1476330oPc) != null) {
            long j = this.q.getPluginInfo().LIZ;
            String gameName = this.q.getPluginInfo().LIZIZ(this.f);
            String gameCategory = ((BootInfoService) this.q.getService(BootInfoService.class)).LJ();
            PluginContext pluginContext = this.q;
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(gameName, "gameName");
            Intrinsics.checkNotNullParameter(gameCategory, "gameCategory");
            if (ownerUserIdString == null) {
                ownerUserIdString = "";
            }
            fullScreenOpenPanel.s = ownerUserIdString;
            fullScreenOpenPanel.f5720t = userId;
            fullScreenOpenPanel.u = String.valueOf(j);
            fullScreenOpenPanel.v = gameName;
            fullScreenOpenPanel.w = gameCategory;
            fullScreenOpenPanel.x = pluginContext;
        }
        panel.registerListener(new InterfaceC1466620o9x() { // from class: X.0oPj
            @Override // X.InterfaceC1466620o9x
            public final void onPanelCreate() {
            }

            @Override // X.InterfaceC1466620o9x
            public final void onPanelInternalDestroy() {
            }

            @Override // X.InterfaceC1466620o9x
            public final void onPanelFromLockScreen() {
                this.a.LJIIZILJ(SonicGamePlugin.SonicState.RESUME, true);
            }

            @Override // X.InterfaceC1466620o9x
            public final void onBackPressed() {
                if (this.a.q.getPluginInfo().LJIILLIIL) {
                    return;
                }
                this.a.q.getRuntime().LIZ();
            }

            @Override // X.InterfaceC1466620o9x
            public final void onPanelCancel() {
                if (this.a.q.getPluginInfo().LJIILLIIL) {
                    return;
                }
                this.a.q.getRuntime().LIZ();
            }
        });
    }

    public final void LJJ(boolean z, boolean z2) {
        int i;
        ILivePluginInstance iLivePluginInstance = this.s;
        if (iLivePluginInstance != null) {
            Bundle bundle = new Bundle();
            bundle.putString("event", "onAnchorShareScreen");
            JSONObject jSONObject = new JSONObject();
            int i2 = 1;
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("action", i);
            if (!z2) {
                i2 = 2;
            }
            jSONObject.put(Scene.SCENE_SERVICE, i2);
            bundle.putString("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            iLivePluginInstance.execCommandSync("command_send_event_to_js_core", bundle);
        }
    }

    @Override // X.InterfaceC1465410o80
    public final <T> void sendEvent(String name, T data) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        C1476410oPk c1476410oPk = this.v;
        c1476410oPk.getClass();
        C1521290pa8 c1521290pa8 = c1476410oPk.LIZ;
        c1521290pa8.getClass();
        if (!c1521290pa8.LIZJ.LJFF) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", name);
            jSONObject.put("data", data);
            c1521290pa8.LIZJ.LJI(name, jSONObject);
        }
    }

    public final void LJIIZILJ(SonicState sonicState, boolean z) {
        ILivePluginInstance iLivePluginInstance;
        SonicState sonicState2;
        C1465310o7q.LJFF("SonicGamePlugin", "sonic state change, cur state: ", this.u, ", to state: ", sonicState, ", force: ", Boolean.valueOf(z), ", sonic instance: ", this.s);
        if (!z && (this.s == null || (sonicState2 = this.u) == sonicState || sonicState2 == SonicState.DESTROY)) {
            return;
        }
        int i = C1476390oPi.LIZ[sonicState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (this.G) {
                        ((InterfaceC1474600oMp) C1486650ogG.LIZJ(InterfaceC1474600oMp.class)).LLJL(this.q.getPluginInfo().LIZIZ);
                    }
                    ILivePluginInstance iLivePluginInstance2 = this.s;
                    if (iLivePluginInstance2 != null) {
                        ILivePluginInstance.DefaultImpls.destroy$default(iLivePluginInstance2, false, 1, null);
                    }
                    this.s = null;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!this.G && (iLivePluginInstance = this.s) != null) {
                iLivePluginInstance.pause();
            }
        } else {
            ILivePluginInstance iLivePluginInstance3 = this.s;
            if (iLivePluginInstance3 != null) {
                iLivePluginInstance3.resume();
            }
        }
        this.u = sonicState;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(com.bytedance.android.live.broadcastgame.opengame.panel.PanelType r6, kotlin.jvm.functions.Function1<? super com.bytedance.android.live.broadcastgame.opengame.panel.PanelType, kotlin.Unit> r7, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r8) {
        /*
            r5 = this;
            java.lang.String r0 = "toType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0oPc r1 = r5.K
            boolean r0 = r1 instanceof X.InterfaceC1476460oPp
            if (r0 != 0) goto L16
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "panel not support switch"
            r1.<init>(r0)
            r8.invoke(r1)
            return
        L16:
            if (r1 == 0) goto L79
            com.bytedance.android.live.broadcastgame.opengame.panel.PanelType r1 = r1.getPanelType()
            if (r1 == 0) goto L79
            if (r1 != r6) goto L24
            r7.invoke(r6)
            return
        L24:
            X.0oNF r0 = com.bytedance.android.live.broadcastgame.opengame.panel.PanelType.Companion
            r0.getClass()
            boolean r0 = X.C1474860oNF.LIZ(r1)
            if (r0 == 0) goto L6d
            com.bytedance.android.live.broadcastgame.opengame.panel.PanelType r0 = com.bytedance.android.live.broadcastgame.opengame.panel.PanelType.PANEL_TYPE_PORTRAIT
            if (r6 != r0) goto L66
            java.lang.String r4 = "玩法将切换为竖全屏"
        L35:
            com.bytedance.android.live.broadcastgame.opengame.panel.PanelType r0 = com.bytedance.android.live.broadcastgame.opengame.panel.PanelType.PANEL_TYPE_LANDSCAPE
            if (r6 != r0) goto L63
            r1 = 100
        L3b:
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            r3 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L58
            com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
            r0.getClass()
            com.bytedance.android.live.broadcastgame.api.InteractGameContext r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LIZJ()
            if (r0 == 0) goto L58
            boolean r0 = r0.j
            if (r0 != r3) goto L58
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r4)
            r1 = 0
        L58:
            r4 = 0
            kotlin.jvm.internal.ALambdaS304S0300000_30 r3 = new kotlin.jvm.internal.ALambdaS304S0300000_30
            r0 = 6
            r3.<init>(r5, r6, r7, r0)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIZILJ(r1, r4, r4, r3)
            return
        L63:
            r1 = 500(0x1f4, double:2.47E-321)
            goto L3b
        L66:
            com.bytedance.android.live.broadcastgame.opengame.panel.PanelType r0 = com.bytedance.android.live.broadcastgame.opengame.panel.PanelType.PANEL_TYPE_LANDSCAPE
            if (r6 != r0) goto L76
            java.lang.String r4 = "玩法将切换为横全屏"
            goto L35
        L6d:
            boolean r0 = X.C1474860oNF.LIZ(r6)
            if (r0 == 0) goto L76
            java.lang.String r4 = "当前玩法将进入全屏模式"
            goto L35
        L76:
            java.lang.String r4 = ""
            goto L35
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin.LJJIFFI(com.bytedance.android.live.broadcastgame.opengame.panel.PanelType, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    @Override // X.InterfaceC1465410o80
    public final void LJ(Context context, String schema, Map<String, ? extends Object> map, final InterfaceC1465460o85 interfaceC1465460o85) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.f5725t = schema;
        LiveSchemaInfo liveSchemaInfo = LiveSchemaInfo.Companion.parse(schema);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start download resource, appId: ");
        sb.append(this.q.getPluginInfo().LIZIZ);
        C1465310o7q.LJFF("SonicGamePlugin", StringBuilderCache.release(sb));
        Object obj = null;
        if (liveSchemaInfo == null) {
            C1465310o7q.LJFF("SonicGamePlugin", "download resource failed, schemaInfo is null");
            if (interfaceC1465460o85 != null) {
                interfaceC1465460o85.LJII(null, "schema error", "Download");
                return;
            }
            return;
        }
        Object[] objArr = new Object[6];
        objArr[0] = "is anchor: ";
        objArr[1] = Boolean.valueOf(this.q.isAnchor());
        int iLJIIL = 2;
        objArr[2] = ", from collect: ";
        if (map != null) {
            obj = map.get("from_collect");
        }
        objArr[3] = obj;
        objArr[4] = ", live start mode: ";
        objArr[5] = Integer.valueOf(LJIIL());
        C1465310o7q.LJFF("SonicGamePlugin", objArr);
        SonicPluginStartParams sonicPluginStartParams = new SonicPluginStartParams(null, null, false, false, false, null, false, 0, 0, false, 0, 0, 4095, null);
        sonicPluginStartParams.getExtraMap().put("key_start_mode", "host");
        Map<String, String> extraMap = sonicPluginStartParams.getExtraMap();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("anchor", this.q.isAnchor());
        if (map == null || !Intrinsics.areEqual(map.get("from_collect"), Boolean.TRUE)) {
            iLJIIL = LJIIL();
        }
        jSONObject.put("live_start_mode", iLJIIL);
        extraMap.put("key_ext_config_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        ILivePluginInstanceLauncher<SonicPluginStartParams, ISonicGameStatusListener> iLivePluginInstanceLauncherLJIJI = LJIJI();
        if (iLivePluginInstanceLauncherLJIJI == null) {
            return;
        }
        iLivePluginInstanceLauncherLJIJI.download(liveSchemaInfo, sonicPluginStartParams, new ISonicGameStatusListener() { // from class: X.0oPb
            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener
            public final void onFirstFrame() {
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener
            public final void onFloatViewFirstFrame() {
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener
            public final void onLoadSuccess(String str, ILivePluginInstance instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener
            public final void onScreenStateChange(int i) {
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener
            public final void onDownLoadSuccess(String str) {
                C1465310o7q.LJFF("SonicGamePlugin", "onDownLoadSuccess, appId: ", str);
                OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.LIZ.q.getService(OpenPlatformMonitorService.class);
                openPlatformMonitorService.getClass();
                openPlatformMonitorService.LIZ("ttlive_open_platform_resource_download", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
                InterfaceC1465460o85 interfaceC1465460o852 = interfaceC1465460o85;
                if (interfaceC1465460o852 != null) {
                    interfaceC1465460o852.LJIIJ(null, this.LIZ.q.getPluginInfo().LIZIZ);
                }
            }

            @Override // com.bytedance.bdp.live.livecontainer.sonicgame.ISonicGameStatusListener
            public final void onGameConfigLoad(JSONObject config) {
                Intrinsics.checkNotNullParameter(config, "config");
                C1465310o7q.LJFF("SonicGamePlugin", "onGameConfigLoad, appId: ", this.LIZ.q.getPluginInfo().LIZIZ, ", config: ", config);
                this.LIZ.q.setArgument("game_config", config);
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener
            public final void onDownloadingProgress(String str, int i) {
                C1465310o7q.LJFF("SonicGamePlugin", "onDownloadingProgress, appId: ", str, ", percentage: ", Integer.valueOf(i));
                InterfaceC1465460o85 interfaceC1465460o852 = interfaceC1465460o85;
                if (interfaceC1465460o852 != null) {
                    interfaceC1465460o852.onDownloadProgress(str, i);
                }
            }

            @Override // com.bytedance.bdp.live.livecontainer.base.ILivePluginStatusListener
            public final void onFail(String str, String str2) {
                C1465310o7q.LJFF("SonicGamePlugin", "onDownloadFail, appId: ", str, ", errorMsg: ", str2);
                OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.LIZ.q.getService(OpenPlatformMonitorService.class);
                openPlatformMonitorService.getClass();
                openPlatformMonitorService.LIZ("ttlive_open_platform_resource_download", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 1, 1, str2).LIZLLL();
                InterfaceC1465460o85 interfaceC1465460o852 = interfaceC1465460o85;
                if (interfaceC1465460o852 != null) {
                    interfaceC1465460o852.LJII(str, str2, "Download");
                }
            }
        });
    }
}
