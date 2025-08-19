package com.bytedance.android.live.broadcastgame.opengame.runtime;

import X.AbstractC1465400o7z;
import X.AbstractC1465510o8A;
import X.AbstractC1816306xC;
import X.C1408240mdn;
import X.C1408250mdo;
import X.C1431000nEV;
import X.C1431010nEW;
import X.C1431210nEq;
import X.C1458540nwv;
import X.C1460750o0U;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1464590o6g;
import X.C1465030o7O;
import X.C1465040o7P;
import X.C1465180o7d;
import X.C1465310o7q;
import X.C1465500o89;
import X.C1465520o8B;
import X.C1465530o8C;
import X.C1465540o8D;
import X.C1465560o8F;
import X.C1465570o8G;
import X.C1465580o8H;
import X.C1465590o8I;
import X.C1465600o8J;
import X.C1465640o8N;
import X.C1465760o8Z;
import X.C1476430oPm;
import X.C1476450oPo;
import X.C1477010oQi;
import X.C1486130ofQ;
import X.C1525450pgq;
import X.C1606010rmm;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162704Zy;
import X.InterfaceC1465150o7a;
import X.InterfaceC1465410o80;
import X.InterfaceC1465420o81;
import X.InterfaceC1465460o85;
import X.InterfaceC1474990oNS;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudNetworkExecutor;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.network.OpenGameApi;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstance;
import com.bytedance.bdp.live.livecontainer.base.ILivePluginInstanceLauncher;
import com.bytedance.bdp.live.livecontainer.sonicgame.ISonicGameStatusListener;
import com.bytedance.bdp.live.livecontainer.sonicgame.SonicPluginStartParams;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class OpenApiSupportPluginRuntime extends AbstractC1465400o7z implements InterfaceC1465460o85 {
    public final C1465030o7O n;
    public C1477010oQi o;
    public C1465760o8Z p;
    public final Lazy q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public C1431000nEV f5723t;

    public void onDownloadProgress(String str, int i) {
    }

    static {
        C2359291HGy.LIZLLL().register(C1465640o8N.class, new AbstractC1816306xC<C1465640o8N>() { // from class: X.0o8O
            public C1465640o8N LIZIZ;

            @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
            public final void setData(Object obj) {
                this.LIZIZ = (C1465640o8N) obj;
            }

            @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
            public final void filter(Map<String, String> map) {
                C1465640o8N c1465640o8N = this.LIZIZ;
                if (c1465640o8N != null && map != null) {
                    map.put("game_name", String.valueOf(c1465640o8N.LIZ));
                    map.put("game_id", String.valueOf(c1465640o8N.LIZIZ));
                    map.put("game_category", String.valueOf(c1465640o8N.LIZJ));
                }
                super.filter(map);
            }

            @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
            public final void filter(Map map, Object obj) {
                C1465640o8N c1465640o8N = (C1465640o8N) obj;
                if (c1465640o8N != null && map != null) {
                    map.put("game_name,", String.valueOf(c1465640o8N.LIZ));
                }
                super.filter(map, c1465640o8N);
            }
        });
    }

    @Override // X.InterfaceC1465010o7M
    public final void LIZ() {
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "hide plugin, transfer state");
        C1477010oQi c1477010oQi = this.o;
        if (c1477010oQi != null) {
            c1477010oQi.LIZ(C1465570o8G.LIZ);
        }
    }

    @Override // X.InterfaceC1465010o7M
    public final String LJ() {
        C1465560o8F c1465560o8FLIZJ = ((BootInfoService) LJIIZILJ().getService(BootInfoService.class)).LIZJ();
        if (c1465560o8FLIZJ != null) {
            return c1465560o8FLIZJ.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1465010o7M
    public final void stopGameCastToAudience() {
        InterfaceC1465410o80 interfaceC1465410o80LJIILLIIL = LJIILLIIL();
        if ((interfaceC1465410o80LJIILLIIL instanceof SonicGamePlugin) && interfaceC1465410o80LJIILLIIL != null) {
            InterfaceC1465410o80 interfaceC1465410o80LJIILLIIL2 = LJIILLIIL();
            Intrinsics.checkNotNull(interfaceC1465410o80LJIILLIIL2, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.opengame.sonicgame.SonicGamePlugin");
            ((SonicGamePlugin) interfaceC1465410o80LJIILLIIL2).LIZ(false);
        }
        LIZ();
    }

    public final InterfaceC1474990oNS LJIJI() {
        C1465760o8Z c1465760o8Z;
        long j;
        if (this.p == null) {
            this.p = new C1465760o8Z(new C1525450pgq(LJIILJJIL().LIZIZ, LJIILJJIL().LIZJ));
        }
        if (LJIILJJIL().LJFF != null && (c1465760o8Z = this.p) != null) {
            File res = LJIILJJIL().LJFF;
            Intrinsics.checkNotNull(res);
            Intrinsics.checkNotNullParameter(res, "res");
            C1476430oPm c1476430oPmLIZJ = C1476450oPo.LIZJ(FilesKt__UtilsKt.resolve(res, "config.json"));
            if (c1476430oPmLIZJ != null) {
                j = c1476430oPmLIZJ.LIZJ;
            } else {
                j = 60000;
            }
            c1465760o8Z.LJI(j);
        }
        C1465760o8Z c1465760o8Z2 = this.p;
        Intrinsics.checkNotNull(c1465760o8Z2);
        return c1465760o8Z2;
    }

    public void stop() {
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyDl1;
        C1465310o7q.LJFF("LiveBasePluginRuntime", "on lifecycle: stop, dispose");
        this.f3381m = false;
        LJIILLIIL().onStop();
        InterfaceC1465420o81 interfaceC1465420o81 = this.k;
        if (interfaceC1465420o81 != null) {
            interfaceC1465420o81.onStop();
        }
        this.a.LIZIZ();
        CloudExecutor cloudExecutor = (CloudExecutor) this.q.getValue();
        cloudExecutor.LIZIZ.clear();
        CloudNetworkExecutor cloudNetworkExecutorLIZLLL = cloudExecutor.LIZLLL();
        cloudNetworkExecutorLIZLLL.LIZ.LIZIZ();
        cloudNetworkExecutorLIZLLL.LIZJ.clear();
        ALogger.i("CloudNetworkExecutor_release", "release finish");
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyDl1 = interactGameContextLIZJ.dl1()) != null) {
            interfaceC1162704ZyDl1.setValue(Boolean.FALSE);
        }
        InteractGameContext interactGameContextLIZJ2 = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ2 != null && (interfaceC1162704ZyBl1 = interactGameContextLIZJ2.bl1()) != null) {
            interfaceC1162704ZyBl1.setValue(null);
        }
        this.n.LIZIZ();
        C1431000nEV c1431000nEV = this.f5723t;
        if (c1431000nEV != null) {
            String str = this.s;
            if (str == null) {
                str = "unknown";
            }
            c1431000nEV.LIZ(str);
        }
    }

    public final void LJIJ() {
        Integer numValueOf;
        String appId = LJIILJJIL().LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch bootinfo, appId:");
        sb.append(appId);
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", StringBuilderCache.release(sb));
        C1431000nEV c1431000nEV = this.f5723t;
        if (c1431000nEV != null) {
            int i = c1431000nEV.LIZIZ;
            c1431000nEV.LIZIZ = i + 1;
            synchronized (c1431000nEV) {
                c1431000nEV.LIZJ.put(Integer.valueOf(i), Long.valueOf(System.nanoTime()));
            }
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        C1408250mdo c1408250mdoLIZ = C1431010nEW.LIZ(LJIIZILJ(), "bootconfig");
        c1408250mdoLIZ.LIZ("0");
        new C1408240mdn(c1408250mdoLIZ).LIZ();
        BootInfoService bootInfoService = (BootInfoService) LJIIZILJ().getService(BootInfoService.class);
        long j = this.d;
        PluginType pluginType = LJIIZILJ().getPluginInfo().LJII;
        bootInfoService.getClass();
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
        Observable<R> map = ((OpenGameApi) C1458540nwv.LIZ().LIZ(OpenGameApi.class)).getBootConfig(appId, j).map(new AFunctionS463S0100000_30((Function1) new ALambdaS155S1100000_30(appId, bootInfoService, 4), 16));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Disposable disposableSubscribe = map.observeOn(Schedulers.io()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(appId, this, numValueOf, 1), 290), new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(appId, this, numValueOf, 2), 290));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.LIZ(disposableSubscribe);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void launch() {
        /*
            r8 = this;
            r7 = 1
            java.lang.Object[] r2 = new java.lang.Object[r7]
            r1 = 0
            java.lang.String r0 = "on lifecycle: launch"
            r2[r1] = r0
            java.lang.String r0 = "LiveBasePluginRuntime"
            X.C1465310o7q.LJFF(r0, r2)
            X.0o80 r0 = r8.LJIILLIIL()
            r0.LJI()
            com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
            r0.getClass()
            com.bytedance.android.live.broadcastgame.api.InteractGameContext r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LIZJ()
            if (r0 == 0) goto L2a
            X.04Zy r1 = r0.dl1()
            if (r1 == 0) goto L2a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L2a:
            com.bytedance.android.live.broadcastgame.api.InteractGameContext r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LIZJ()
            if (r0 == 0) goto L96
            X.04Zy r3 = r0.bl1()
            if (r3 == 0) goto L96
            X.0o0U r2 = new X.0o0U
            X.0o6g r0 = r8.LJIILJJIL()
            java.lang.String r5 = r0.LIZIZ
            X.0o6g r1 = r8.LJIILJJIL()
            boolean r0 = r8.e
            java.lang.String r4 = r1.LIZIZ(r0)
            X.0nEt r6 = com.bytedance.android.live.broadcastgame.api.openplatform.PluginType.Companion
            X.0o6g r0 = r8.LJIILJJIL()
            com.bytedance.android.live.broadcastgame.api.openplatform.PluginType r1 = r0.LJII
            r6.getClass()
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.live.broadcastgame.api.openplatform.PluginType r0 = X.C1431240nEt.LIZIZ(r0)
            if (r0 == 0) goto Laf
            int[] r1 = X.C1431190nEo.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r7) goto Lac
            r0 = 2
            if (r1 == r0) goto La9
            r0 = 3
            if (r1 != r0) goto Laf
            com.bytedance.android.live.broadcastgame.api.model.InteractID r0 = com.bytedance.android.live.broadcastgame.api.model.InteractID.SonicMiniGame
        L78:
            r2.<init>(r5, r4, r0)
            X.0o6g r0 = r8.LJIILJJIL()
            java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r0.LIZLLL
            java.lang.String r0 = "OPEN_APP_ICON_URL"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L8f
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L91
        L8f:
            java.lang.String r1 = ""
        L91:
            r2.LIZLLL = r1
            r3.setValue(r2)
        L96:
            kotlin.Lazy r0 = r8.q
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor r1 = (com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor) r1
            int r0 = com.bytedance.android.live.broadcastgame.opengame.cloud.CloudExecutor.LIZLLL
            X.0oOv r0 = new X.0oOv
            r0.<init>()
            r1.LJ(r0)
            return
        La9:
            com.bytedance.android.live.broadcastgame.api.model.InteractID r0 = com.bytedance.android.live.broadcastgame.api.model.InteractID.OpenMicroApp
            goto L78
        Lac:
            com.bytedance.android.live.broadcastgame.api.model.InteractID r0 = com.bytedance.android.live.broadcastgame.api.model.InteractID.OpenGame
            goto L78
        Laf:
            com.bytedance.android.live.broadcastgame.api.model.InteractID r0 = com.bytedance.android.live.broadcastgame.api.model.InteractID.Unknown
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime.launch():void");
    }

    @Override // X.InterfaceC1465010o7M
    public final void LJI() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "retry plugin, transfer state, appId: ", LJIIZILJ().getPluginInfo().LIZIZ);
        C1477010oQi c1477010oQi = this.o;
        if (c1477010oQi != null) {
            c1477010oQi.LIZ(C1465590o8I.LIZ);
        }
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) LJIIZILJ().getService(OpenPlatformMonitorService.class);
        openPlatformMonitorService.getClass();
        OpenPlatformMonitorUtils.LIZIZ = -1L;
        OpenPlatformMonitorUtils.LIZIZ = -1L;
        openPlatformMonitorService.LIZ("ttlive_open_platform_retry", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, null, null).LIZLLL();
        LJIIZILJ().setArgument("is_retry", Boolean.TRUE);
        if (!this.e) {
            this.l = true;
        }
        C1464590o6g c1464590o6gLJIILJJIL = LJIILJJIL();
        C1465560o8F c1465560o8F = c1464590o6gLJIILJJIL.LJ;
        if (c1465560o8F != null) {
            C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "boot info has successfully requested, transfer state");
            C1477010oQi c1477010oQi2 = this.o;
            if (c1477010oQi2 != null) {
                c1477010oQi2.LIZ(new C1465500o89(c1465560o8F));
            }
        } else {
            LJIJ();
        }
        File file = c1464590o6gLJIILJJIL.LJFF;
        String currentUserIdStr = null;
        if (file != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resource has downloaded, transfer state, file: ");
            sb.append(file);
            C1465310o7q.LJFF("OpenApiSupportPluginRuntime", StringBuilderCache.release(sb));
            C1477010oQi c1477010oQi3 = this.o;
            if (c1477010oQi3 != null) {
                c1477010oQi3.LIZ(new C1465530o8C(file));
            }
        } else {
            LJIILLIIL().LJ(this.b, c1464590o6gLJIILJJIL.LJI, null, this);
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_name", LJIIZILJ().getPluginInfo().LIZIZ(LJIIZILJ().isAnchor())), TuplesKt.to("game_id", LJIIZILJ().getPluginInfo().LIZIZ), TuplesKt.to("game_type", LJIIZILJ().getPluginInfo().LJII.name()));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        mapMutableMapOf.put("user_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_game_retry", mapMutableMapOf, Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1465010o7M
    public final void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "stop plugin, transfer state", ", reason: ", reason);
        this.s = reason;
        C1477010oQi c1477010oQi = this.o;
        if (c1477010oQi != null) {
            c1477010oQi.LIZ(C1465600o8J.LIZ);
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C1465640o8N.class);
        if (filter != null) {
            filter.setData(null);
        }
    }

    @Override // X.InterfaceC1465010o7M
    public final void LIZJ(boolean z) {
        SonicGamePlugin sonicGamePlugin;
        InterfaceC1465410o80 interfaceC1465410o80LJIILLIIL = LJIILLIIL();
        if ((interfaceC1465410o80LJIILLIIL instanceof SonicGamePlugin) && (sonicGamePlugin = (SonicGamePlugin) interfaceC1465410o80LJIILLIIL) != null && z) {
            ILivePluginInstanceLauncher<SonicPluginStartParams, ISonicGameStatusListener> iLivePluginInstanceLauncherLJIJI = sonicGamePlugin.LJIJI();
            if (iLivePluginInstanceLauncherLJIJI != null) {
                iLivePluginInstanceLauncherLJIJI.setSurface(sonicGamePlugin.q.getPluginInfo().LIZIZ, null);
            }
            sonicGamePlugin.LJJ(false, false);
        }
    }

    @Override // X.InterfaceC1465010o7M
    public final void LJIIJJI(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "fail plugin, transfer state, error msg: ", errorMsg);
        C1477010oQi c1477010oQi = this.o;
        if (c1477010oQi != null) {
            c1477010oQi.LIZ(new C1465540o8D(errorMsg));
        }
    }

    @Override // X.InterfaceC1465010o7M
    public void LJIIIZ(Map<String, String> map) {
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "show plugin, transfer state");
        if (this.r) {
            LJIIZILJ().setArgument("first_launch", Boolean.FALSE);
        }
        this.r = true;
        C1477010oQi c1477010oQi = this.o;
        if (c1477010oQi != null) {
            c1477010oQi.LIZ(new C1465520o8B(map));
        }
        String strLIZIZ = LJIIZILJ().getPluginInfo().LIZIZ(LJIIZILJ().isAnchor());
        long j = LJIIZILJ().getPluginInfo().LIZ;
        String strLJ = ((BootInfoService) LJIIZILJ().getService(BootInfoService.class)).LJ();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C1465640o8N.class);
        if (filter != null) {
            filter.setData(new C1465640o8N(strLIZIZ, Long.valueOf(j), strLJ));
        }
    }

    public void onEventEnter(AbstractC1465510o8A pluginEvent) {
        Intrinsics.checkNotNullParameter(pluginEvent, "pluginEvent");
        if (pluginEvent instanceof C1465500o89) {
            if (!((C1465500o89) pluginEvent).LIZ.LIZIZ.LIZJ) {
                C1465030o7O c1465030o7O = this.n;
                synchronized (c1465030o7O) {
                    if (c1465030o7O.LIZJ == 0) {
                        c1465030o7O.LIZJ++;
                        if (c1465030o7O.LIZJ == 1) {
                            C1465310o7q.LJI("游戏IM startFetchMessage", "");
                            IMessageManager iMessageManager = c1465030o7O.LIZLLL;
                            if (iMessageManager != null) {
                                iMessageManager.startMessage();
                            }
                        }
                    }
                }
                return;
            }
            C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "IM is disabled");
        }
    }

    public void LJIIJ(File file, String str) {
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "download resource success, transfer state, appId: ", str);
        C1477010oQi c1477010oQi = this.o;
        if (c1477010oQi != null) {
            c1477010oQi.LIZ(new C1465530o8C(file));
        }
    }

    @Override // X.InterfaceC1465010o7M
    public final void notifyStartLinkCastResult(boolean z, Surface surface, int i) {
        SonicGamePlugin sonicGamePlugin;
        InterfaceC1465410o80 interfaceC1465410o80LJIILLIIL = LJIILLIIL();
        if ((interfaceC1465410o80LJIILLIIL instanceof SonicGamePlugin) && (sonicGamePlugin = (SonicGamePlugin) interfaceC1465410o80LJIILLIIL) != null && z) {
            ILivePluginInstanceLauncher<SonicPluginStartParams, ISonicGameStatusListener> iLivePluginInstanceLauncherLJIJI = sonicGamePlugin.LJIJI();
            if (iLivePluginInstanceLauncherLJIJI != null) {
                iLivePluginInstanceLauncherLJIJI.setSurface(sonicGamePlugin.q.getPluginInfo().LIZIZ, surface);
            }
            sonicGamePlugin.LJJ(true, false);
            ILivePluginInstance iLivePluginInstance = sonicGamePlugin.s;
            if (iLivePluginInstance != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("fps", i);
                iLivePluginInstance.execCommandSync("command_set_sonic_preferred_fps", bundle);
            }
        }
    }

    @Override // X.InterfaceC1465460o85
    public final void LJII(String str, String str2, String stage) {
        String str3;
        Intrinsics.checkNotNullParameter(stage, "stage");
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "download resource fail, transfer state, appId: ", str);
        C1477010oQi c1477010oQi = this.o;
        if (c1477010oQi != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download resource fail, appId: ");
            String str4 = "null";
            if (str == null) {
                str3 = "null";
            } else {
                str3 = str;
            }
            sb.append(str3);
            sb.append(", errorMsg: ");
            if (str2 != null) {
                str4 = str2;
            }
            sb.append(str4);
            c1477010oQi.LIZ(new C1465540o8D(StringBuilderCache.release(sb)));
        }
        InterfaceC1465420o81 interfaceC1465420o81 = this.k;
        if (interfaceC1465420o81 != null) {
            interfaceC1465420o81.LJII(str, str2, stage);
        }
        ToastUtil.centerToast("功能加载失败");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenApiSupportPluginRuntime(Context context, DataCenter dataCenter, long j, boolean z, InterfaceC1465150o7a interfaceC1465150o7a, C1465030o7O gameIMManager) {
        super(context, dataCenter, j, z, interfaceC1465150o7a);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameIMManager, "gameIMManager");
        this.n = gameIMManager;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 394));
    }

    public final void LJIJJ(long j, String appId, String appVersion, String schema, PluginType pluginType, Map params, boolean z) {
        String strLJIIIZ;
        Integer num;
        InterfaceC1465410o80 lynxOpenPlugin;
        IHostApp iHostAppLJ;
        IHostOpenPlatformGameService openPlatformGameService;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        Intrinsics.checkNotNullParameter(params, "params");
        this.l = z;
        Object obj = params.get("metrics");
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        ((Boolean) obj).booleanValue();
        this.h = new C1464590o6g(j, appId, appVersion, params, schema, pluginType);
        LJIILJJIL().LJIIIZ = this.d;
        C1464590o6g c1464590o6gLJIILJJIL = LJIILJJIL();
        if (this.e) {
            C1464280o6B c1464280o6BLIZ = LJIILL().LIZ();
            if (c1464280o6BLIZ != null) {
                strLJIIIZ = c1464280o6BLIZ.LJIIIZ();
                if (strLJIIIZ == null) {
                }
            }
            strLJIIIZ = "";
        } else {
            Object obj2 = params.get("developer");
            if (obj2 instanceof String) {
                strLJIIIZ = (String) obj2;
                if (strLJIIIZ == null) {
                }
            }
            strLJIIIZ = "";
        }
        c1464590o6gLJIILJJIL.getClass();
        c1464590o6gLJIILJJIL.LJIIJ = strLJIIIZ;
        String appName = LJIILJJIL().LIZIZ(this.e);
        int iLIZ = C1465180o7d.LIZ(LJIILJJIL().LJI);
        C1464590o6g c1464590o6gLJIILJJIL2 = LJIILJJIL();
        if (this.e) {
            C1463530o4y c1463530o4yLJ = c1464590o6gLJIILJJIL2.LJ();
            if (c1463530o4yLJ != null) {
                c1463530o4yLJ.LIZ();
            }
        } else {
            Object obj3 = c1464590o6gLJIILJJIL2.LIZLLL.get("game_type");
            if ((obj3 instanceof Integer) && (num = (Integer) obj3) != null) {
                num.intValue();
            }
        }
        Intrinsics.checkNotNullParameter(appName, "appName");
        C1465040o7P.LIZ = iLIZ;
        System.currentTimeMillis();
        C1465310o7q.LJFF("LiveBasePluginRuntime", "start plugin internal, is anchor: ", Boolean.valueOf(this.e), ", appId: ", appId, ", app version: ", appVersion, ", plugin type: ", pluginType);
        C1465310o7q.LJFF("LiveBasePluginRuntime", "create plugin context");
        PluginContext pluginContextLJIILIIL = LJIILIIL(params);
        Intrinsics.checkNotNullParameter(pluginContextLJIILIIL, "<set-?>");
        this.g = pluginContextLJIILIIL;
        C1465310o7q.LJFF("LiveBasePluginRuntime", "create plugin instance");
        int i = C1431210nEq.LIZ[pluginType.ordinal()];
        if (i == 1 || i != 2) {
            lynxOpenPlugin = new LynxOpenPlugin(LJIIZILJ());
        } else {
            lynxOpenPlugin = new SonicGamePlugin(LJIIZILJ());
        }
        this.i = lynxOpenPlugin;
        LJIIZILJ().setArgument("first_launch", Boolean.TRUE);
        PluginContext pluginContextLJIIZILJ = LJIIZILJ();
        Boolean bool = Boolean.FALSE;
        pluginContextLJIIZILJ.setArgument("is_retry", bool);
        LJIIZILJ().setArgument("auto_launch", bool);
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "create stateMachine, start launch");
        C1477010oQi c1477010oQi = new C1477010oQi(LJIILJJIL(), this, new OpenApiSupportPluginRuntime$startPluginInternal$1(this));
        this.o = c1477010oQi;
        c1477010oQi.LIZ(C1465580o8H.LIZ);
        LJIILLIIL().LJ(this.b, schema, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_collect", Boolean.valueOf(Intrinsics.areEqual(params.get("source"), (Object) 3)))), this);
        this.f5723t = new C1431000nEV(LJIIZILJ());
        LJIJ();
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (iHostAppLJ = c1486130ofQ.LJ()) != null && (openPlatformGameService = iHostAppLJ.getOpenPlatformGameService()) != null) {
            openPlatformGameService.updateMicroRecord(schema);
        }
    }
}
