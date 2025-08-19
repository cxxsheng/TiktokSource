package com.bytedance.android.live.broadcastgame.opengame.runtime;

import X.AbstractC1476310oPa;
import X.C1463590o54;
import X.C1465310o7q;
import X.C1474760oN5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1465150o7a;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466740oA9;
import X.InterfaceC1476330oPc;
import X.InterfaceC1476480oPr;
import X.InterfaceC1476490oPs;
import X.InterfaceC1476700oQD;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.service.SimplePanelStateDispatchService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class LiveBasePluginWithPanel extends AbstractC1476310oPa implements InterfaceC1466740oA9 {
    public static final /* synthetic */ int p = 0;
    public final PluginContext j;
    public InterfaceC1476490oPs k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super String, Unit> f5722m;
    public final Lazy n;
    public final Lazy o;

    public abstract InterfaceC1476490oPs LJIIJJI();

    public boolean LJIILJJIL() {
        return true;
    }

    public abstract void LJIILL(InterfaceC1476330oPc interfaceC1476330oPc);

    @Override // X.InterfaceC1466740oA9
    public final void onEnterBackground() {
    }

    @Override // X.InterfaceC1466740oA9
    public final void onEnterForeground() {
    }

    public final int LJIIL() {
        if (this.j.isAnchor()) {
            return 1;
        }
        if (this.j.getPluginInfo().LJIIL) {
            return 2;
        }
        return 3;
    }

    public final void LJIILIIL() {
        this.k = LJIIJJI();
        this.l = AFLambdaS328S0000000_30.get$arr$(231);
        this.f5722m = new ALambdaS914S0100000_30(this, 625);
        InterfaceC1476490oPs interfaceC1476490oPs = this.k;
        if (interfaceC1476490oPs != null) {
            interfaceC1476490oPs.LIZIZ();
        }
        InterfaceC1476490oPs interfaceC1476490oPs2 = this.k;
        if (interfaceC1476490oPs2 != null) {
            interfaceC1476490oPs2.LIZ(null, new ALambdaS914S0100000_30(this, 626));
        }
    }

    @Override // X.AbstractC1476310oPa, X.InterfaceC1465410o80
    public void onHide() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        super.onHide();
        InterfaceC1476490oPs interfaceC1476490oPs = this.k;
        if (interfaceC1476490oPs != null) {
            interfaceC1476490oPs.LIZ(null, AFLambdaS388S0000000_30.get$arr$(120));
        }
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162204ZtFl1 = interactGameContextLIZJ.fl1()) != null) {
            interfaceC1162204ZtFl1.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1465410o80
    public void LJI() {
        C1465310o7q.LJFF("LiveBasePlugin", "on lifecycle: onLaunch");
        InterfaceC1466590o9u interfaceC1466590o9uLJIIIZ = LJIIIZ();
        if (interfaceC1466590o9uLJIIIZ != null) {
            interfaceC1466590o9uLJIIIZ.launch();
        }
        if (LJIILJJIL() && this.k == null) {
            C1465310o7q.LJFF("LiveBasePluginWithPanel", "on lifecycle: onLaunch, init panel on launch");
            LJIILIIL();
        }
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1474760oN5.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableSubscribe = RxUtilKt.LJ(observableLIZIZ).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 627), 289), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(64), 289));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.LIZ(disposableSubscribe);
    }

    @Override // X.InterfaceC1465410o80
    public void onStart() {
        C1465310o7q.LJFF("LiveBasePlugin", "on lifecycle: onStart");
        this.g = false;
        InterfaceC1466590o9u interfaceC1466590o9uLJIIIZ = LJIIIZ();
        if (interfaceC1466590o9uLJIIIZ != null) {
            interfaceC1466590o9uLJIIIZ.start();
        }
        if (!LJIILJJIL() && this.k == null) {
            C1465310o7q.LJFF("LiveBasePluginWithPanel", "on lifecycle: onStart, init panel on start");
            LJIILIIL();
        }
        C1465310o7q.LJFF("LiveBasePluginWithPanel", "register panel state listener");
        SimplePanelStateDispatchService simplePanelStateDispatchService = (SimplePanelStateDispatchService) this.o.getValue();
        simplePanelStateDispatchService.getClass();
        ((ArrayList) simplePanelStateDispatchService.c).add(this);
    }

    @Override // X.InterfaceC1465410o80
    public void onStop() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        C1465310o7q.LJFF("LiveBasePlugin", "on lifecycle: onStop, dispose");
        this.a.LIZIZ();
        InterfaceC1466590o9u interfaceC1466590o9uLJIIIZ = LJIIIZ();
        if (interfaceC1466590o9uLJIIIZ != null) {
            interfaceC1466590o9uLJIIIZ.stop();
        }
        ((ArrayList) this.b.a).clear();
        InterfaceC1476480oPr interfaceC1476480oPr = this.e;
        if (interfaceC1476480oPr != null) {
            interfaceC1476480oPr.release();
        }
        InterfaceC1465150o7a pluginDebugger = this.c.getPluginDebugger();
        if (pluginDebugger != null) {
            pluginDebugger.stopDebug();
        }
        InterfaceC1476490oPs interfaceC1476490oPs = this.k;
        if (interfaceC1476490oPs != null) {
            interfaceC1476490oPs.LIZ(null, AFLambdaS388S0000000_30.get$arr$(122));
        }
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162204ZtFl1 = interactGameContextLIZJ.fl1()) != null) {
            interfaceC1162204ZtFl1.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveBasePluginWithPanel(PluginContext pluginContext) {
        super(pluginContext);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.j = pluginContext;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 392));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 393));
    }

    @Override // X.InterfaceC1465410o80
    public final void onFail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        C1465310o7q.LJFF("LiveBasePlugin", "on lifecycle: onFail, error: ", error);
        this.g = true;
        InterfaceC1466590o9u interfaceC1466590o9uLJIIIZ = LJIIIZ();
        if (interfaceC1466590o9uLJIIIZ != null) {
            interfaceC1466590o9uLJIIIZ.fail(error);
        }
        InterfaceC1476490oPs interfaceC1476490oPs = this.k;
        if (interfaceC1476490oPs != null) {
            interfaceC1476490oPs.LIZ(null, AFLambdaS388S0000000_30.get$arr$(119));
        }
    }

    @Override // X.InterfaceC1465410o80
    public void onShow(Map<String, String> map) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        InterfaceC1476700oQD interfaceC1476700oQD;
        C1465310o7q.LJFF("LiveBasePlugin", "on lifecycle: onShow");
        this.i = System.currentTimeMillis();
        InterfaceC1466590o9u interfaceC1466590o9uLJIIIZ = LJIIIZ();
        if (interfaceC1466590o9uLJIIIZ != null) {
            interfaceC1466590o9uLJIIIZ.show(map);
        }
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) this.c.getService(OpenPlatformMonitorService.class);
        boolean z = this.g;
        openPlatformMonitorService.getClass();
        openPlatformMonitorService.LIZ("ttlive_open_platform_panel_show", LiveTracingMonitor.EventType.BUSSINESS_API_CALL, z ? 1 : 0, null, null).LIZLLL();
        if (openPlatformMonitorService.a.getPluginInfo().LJII == PluginType.LYNX && OpenPlatformMonitorUtils.LIZIZ > 0 && OpenPlatformMonitorUtils.LIZJ > 0) {
            openPlatformMonitorService.LJIIJ(System.currentTimeMillis() - OpenPlatformMonitorUtils.LIZIZ);
        }
        if (this.k == null) {
            C1465310o7q.LJFF("LiveBasePluginWithPanel", "on lifecycle: onShow, init panel on show");
            LJIILIIL();
        }
        InterfaceC1476490oPs interfaceC1476490oPs = this.k;
        if ((interfaceC1476490oPs instanceof InterfaceC1476700oQD) && (interfaceC1476700oQD = (InterfaceC1476700oQD) interfaceC1476490oPs) != null) {
            C1465310o7q.LJFF("LiveBasePluginWithPanel", "create lazy panel if not");
            interfaceC1476700oQD.LIZJ();
        }
        InterfaceC1476490oPs interfaceC1476490oPs2 = this.k;
        if (interfaceC1476490oPs2 != null) {
            interfaceC1476490oPs2.LIZ(null, AFLambdaS388S0000000_30.get$arr$(BuildConfig.VERSION_CODE));
        }
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162204ZtFl1 = interactGameContextLIZJ.fl1()) != null) {
            interfaceC1162204ZtFl1.setValue(Boolean.TRUE);
        }
    }

    public final void LJIILLIIL(Function0<Unit> function0, Function1<? super InterfaceC1476330oPc, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC1476490oPs interfaceC1476490oPs = this.k;
        if (interfaceC1476490oPs != null) {
            interfaceC1476490oPs.LIZ(function0, new ALambdaS914S0100000_30(block, (Function1<? super C1463590o54, Unit>) 628));
        }
    }
}
