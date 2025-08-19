package com.bytedance.android.live.broadcast.live.streampage;

import X.C0PH9;
import X.C0PM3;
import X.C0QJO;
import X.C0QJP;
import X.C0QJQ;
import X.C0QJR;
import X.C0QJT;
import X.C0QK6;
import X.C0QKC;
import X.C0QKE;
import X.C1295704vQ;
import X.C1454900nr3;
import X.C638960Ov5;
import X.C672150QHy;
import X.InterfaceC1427500n8r;
import X.InterfaceC1433500nIX;
import X.InterfaceC1447900nfl;
import X.InterfaceC638270Oty;
import X.InterfaceC639050OvE;
import X.InterfaceC672660QJx;
import android.app.Activity;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.live.streampage.listener.OnRoomBindInternalListener;
import com.bytedance.android.live.broadcast.monitor.AnchorPerformanceMonitor;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastStreamDestroyReason;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BroadcastRoomMediaCorePath extends C0QKC implements C0QKE {
    public final C0QK6 a;
    public InterfaceC1447900nfl b;
    public final BroadcastEffectProxyManager c;
    public boolean d;
    public boolean e;
    public final C672150QHy f;
    public final ArrayList<C0QJP> g;
    public final ArrayList<C0QJP> h;
    public final CompositeDisposable i;
    public InterfaceC639050OvE j;

    @Override // X.C0QKC, X.C0QKA
    public final void onPause() {
        InterfaceC639050OvE interfaceC639050OvELIZIZ;
        C0QJT c0qjt = (C0QJT) this.a.e.getAbility(C0QJT.class);
        if (c0qjt != null && !c0qjt.LLJILJIL() && (interfaceC639050OvELIZIZ = BroadcastLiveStreamPool.LIZIZ()) != null) {
            interfaceC639050OvELIZIZ.pause("live pause");
        }
    }

    @Override // X.C0QKA
    public final void onDestroy() {
        this.i.clear();
        Iterator<C0QJP> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        Iterator<C0QJP> it2 = this.h.iterator();
        while (it2.hasNext()) {
            it2.next().onDestroy();
        }
        this.g.clear();
        this.h.clear();
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null) && new SSettingKey<Boolean>() { // from class: X.0OoH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && this.d) {
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            if (activityLIZLLL != null) {
                if (Intrinsics.areEqual(activityLIZLLL.getClass(), ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(37))) {
                    ALogger.i("LiveBroadcastFunctionBridge", "jump to multi camera do not release.");
                    return;
                }
            }
        }
        HashMap<String, InterfaceC639050OvE> map = BroadcastLiveStreamPool.LIZ;
        BroadcastLiveStreamPool.LIZLLL(BroadcastStreamDestroyReason.EXIT_ROOM);
    }

    @Override // X.C0QKC, X.C0QKA
    public final void onResume() {
        InterfaceC638270Oty interfaceC638270OtyLJ;
        LiveMode liveMode;
        C0QJT c0qjt = (C0QJT) this.a.e.getAbility(C0QJT.class);
        boolean zLLJILLL = false;
        if (c0qjt != null && !c0qjt.LLJILJIL()) {
            InterfaceC639050OvE interfaceC639050OvELIZIZ = BroadcastLiveStreamPool.LIZIZ();
            if (C0QJR.LIZ.getValue().booleanValue() && NewShellFragmentConfig.LIZ()) {
                C0QK6 c0qk6 = this.a;
                InterfaceC638270Oty interfaceC638270OtyLJ2 = null;
                if (c0qk6 == null) {
                    interfaceC638270OtyLJ = null;
                } else {
                    interfaceC638270OtyLJ = c0qk6.LJ(InterfaceC672660QJx.class, this);
                }
                InterfaceC672660QJx interfaceC672660QJx = (InterfaceC672660QJx) interfaceC638270OtyLJ;
                if (interfaceC672660QJx != null) {
                    liveMode = interfaceC672660QJx.getLiveMode();
                } else {
                    liveMode = null;
                }
                if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.MEDIA) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not resume without video. ");
                    sb.append(liveMode);
                    ALogger.i("VideoAudioEffectCoreManager", StringBuilderCache.release(sb));
                    return;
                }
                C0QK6 c0qk62 = this.a;
                if (c0qk62 != null) {
                    interfaceC638270OtyLJ2 = c0qk62.LJ(InterfaceC672660QJx.class, this);
                }
                InterfaceC672660QJx interfaceC672660QJx2 = (InterfaceC672660QJx) interfaceC638270OtyLJ2;
                if (interfaceC672660QJx2 != null) {
                    zLLJILLL = interfaceC672660QJx2.LLJILLL();
                }
                this.e = zLLJILLL;
            }
            if (C0QJQ.LIZ.getValue().booleanValue() && this.d && this.e) {
                if (interfaceC639050OvELIZIZ != null) {
                    interfaceC639050OvELIZIZ.resume("live_resume_in_preview");
                }
            } else if (interfaceC639050OvELIZIZ != null) {
                interfaceC639050OvELIZIZ.resume("live resume");
            }
        }
    }

    @Override // X.C0QKA
    public final void onCreate() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean bool = ((C0QJO) this.a.LIZJ()).LIZ;
        boolean z = false;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = zBooleanValue;
        Boolean bool2 = ((C0QJO) this.a.LIZJ()).LIZIZ;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        this.e = zBooleanValue2;
        if (Intrinsics.areEqual(((C0QJO) this.a.LIZJ()).LJII, Boolean.TRUE)) {
            ALogger.i("LiveBroadcastFunctionBridge", "need destroyLiveStream at first");
            HashMap<String, InterfaceC639050OvE> map = BroadcastLiveStreamPool.LIZ;
            BroadcastLiveStreamPool.LIZLLL(BroadcastStreamDestroyReason.NEED_RESTART_IN_ROOM);
        }
        HashMap<String, InterfaceC639050OvE> map2 = BroadcastLiveStreamPool.LIZ;
        BroadcastLiveStreamPool.LIZJ("BroadcastRoom", new C638960Ov5(((C0QJO) this.a.LIZJ()).LIZLLL, ((C0QJO) this.a.LIZJ()).LJFF), this.a.a.getContext(), false);
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a.a.getContext());
        if (fragmentActivityLIZIZ != null) {
            final BroadcastEffectProxyManager broadcastEffectProxyManager = this.c;
            if (this.d && this.e) {
                z = true;
            }
            broadcastEffectProxyManager.getClass();
            broadcastEffectProxyManager.c = new EffectLiveBroadcastActivityProxy(fragmentActivityLIZIZ, z);
            EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ = broadcastEffectProxyManager.LIZJ();
            InterfaceC1433500nIX interfaceC1433500nIX = new InterfaceC1433500nIX() { // from class: X.0QJS
                @Override // X.InterfaceC1433500nIX
                public final long getRoomID() {
                    C0PH9 c0ph9 = broadcastEffectProxyManager.f;
                    if (c0ph9 != null) {
                        return c0ph9.getRoomId();
                    }
                    return 0L;
                }
            };
            effectLiveBroadcastActivityProxyLIZJ.getClass();
            effectLiveBroadcastActivityProxyLIZJ.B = interfaceC1433500nIX;
            if (LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE.getValue().booleanValue()) {
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ2 = broadcastEffectProxyManager.LIZJ();
                InterfaceC1427500n8r interfaceC1427500n8r = new InterfaceC1427500n8r() { // from class: X.0QJV
                    @Override // X.InterfaceC1427500n8r
                    public final void LIZ() {
                        C0QJW c0qjw = broadcastEffectProxyManager.d;
                        if (c0qjw != null) {
                            c0qjw.LIZ();
                        }
                    }

                    @Override // X.InterfaceC1427500n8r
                    public final void LIZIZ(Sticker sticker) {
                        Intrinsics.checkNotNullParameter(sticker, "sticker");
                        C0QJW c0qjw = broadcastEffectProxyManager.d;
                        if (c0qjw != null) {
                            c0qjw.LIZIZ(sticker);
                        }
                    }
                };
                effectLiveBroadcastActivityProxyLIZJ2.getClass();
                effectLiveBroadcastActivityProxyLIZJ2.C = interfaceC1427500n8r;
            }
        } else {
            ALogger.e("LiveBroadcastFunctionBridge", "onCreate: fragmentActivity is null");
        }
        this.g.add(this.f);
        this.g.add(new C0QJP() { // from class: X.0Ov4
            public C631010OiG a;

            @Override // X.C0QJP
            public final void onDestroy() {
                C631010OiG c631010OiG = this.a;
                if (c631010OiG != null) {
                    c631010OiG.LIZIZ();
                }
                this.a = null;
            }

            @Override // X.C0QJP
            public final void LIZIZ(SurfaceView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.C0QJP
            public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
                Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
            }

            @Override // X.C0QJP
            public final void LIZ(InterfaceC639050OvE controller) {
                Intrinsics.checkNotNullParameter(controller, "controller");
                C631010OiG c631010OiG = new C631010OiG(new WeakReference(controller.getLiveStream()));
                this.a = c631010OiG;
                c631010OiG.LJ();
            }
        });
        ArrayList<C0QJP> arrayList = this.g;
        final LiveMode liveMode = ((C0QJO) this.a.LIZJ()).LJ;
        arrayList.add(new C0QJP(liveMode) { // from class: X.0Ov3
            public final LiveMode a;
            public AnchorPerformanceMonitor b;

            @Override // X.C0QJP
            public final void onDestroy() {
                AnchorPerformanceMonitor anchorPerformanceMonitor = this.b;
                if (anchorPerformanceMonitor != null) {
                    anchorPerformanceMonitor.LJ.clear();
                }
                this.b = null;
            }

            @Override // X.C0QJP
            public final void LIZIZ(SurfaceView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.C0QJP
            public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
                Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
            }

            {
                Intrinsics.checkNotNullParameter(liveMode, "liveMode");
                this.a = liveMode;
            }

            @Override // X.C0QJP
            public final void LIZ(InterfaceC639050OvE controller) {
                Intrinsics.checkNotNullParameter(controller, "controller");
                InterfaceC639450Ovs liveStream = controller.getLiveStream();
                if (liveStream != null) {
                    AnchorPerformanceMonitor anchorPerformanceMonitorLIZ = C636980Ort.LIZ(liveStream, this.a);
                    this.b = anchorPerformanceMonitorLIZ;
                    if (anchorPerformanceMonitorLIZ != null) {
                        anchorPerformanceMonitorLIZ.LIZ();
                    }
                }
            }
        });
        this.g.add(this.c);
        ArrayList<C0QJP> arrayList2 = this.g;
        DataCenter dataCenterLJFF = this.a.LJFF();
        LiveMode liveMode2 = ((C0QJO) this.a.LIZJ()).LJ;
        InterfaceC1447900nfl interfaceC1447900nfl = this.b;
        if (interfaceC1447900nfl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
            interfaceC1447900nfl = null;
        }
        arrayList2.add(new OnRoomBindInternalListener(dataCenterLJFF, liveMode2, interfaceC1447900nfl));
        ALogger.e("LiveBroadcastFunctionBridge", "BroadcastRoomMediaCorePath onCreate");
    }

    public final void LJIIIZ(C0PM3 callback) {
        Disposable disposableLJI;
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC639050OvE interfaceC639050OvE = this.j;
        if (interfaceC639050OvE != null && (disposableLJI = interfaceC639050OvE.LJI(new ALambdaS899S0100000_15(callback, 17))) != null) {
            RxUtilKt.LIZIZ(disposableLJI, this.i);
        }
    }

    public final void LJIIIIZZ(SurfaceView targetView) {
        Disposable disposableLJI;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ALogger.e("LiveBroadcastFunctionBridge", "liveStreamController onSurfaceViewReady1");
        InterfaceC639050OvE interfaceC639050OvE = this.j;
        if (interfaceC639050OvE != null && (disposableLJI = interfaceC639050OvE.LJI(new ALambdaS488S0200000_15(this, targetView, 8))) != null) {
            RxUtilKt.LIZIZ(disposableLJI, this.i);
        }
    }

    @Override // X.C0QKE
    public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
        Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
        ALogger.e("LiveBroadcastFunctionBridge", "liveStreamController onRoomBind");
        Iterator<C0QJP> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().LJJLIIIJJIZ(roomDelegate);
        }
        Iterator<C0QJP> it2 = this.h.iterator();
        while (it2.hasNext()) {
            it2.next().LJJLIIIJJIZ(roomDelegate);
        }
    }

    public BroadcastRoomMediaCorePath(C0QK6 broadcastStreamScene) {
        Intrinsics.checkNotNullParameter(broadcastStreamScene, "broadcastStreamScene");
        this.a = broadcastStreamScene;
        this.c = new BroadcastEffectProxyManager(this);
        this.f = new C672150QHy(broadcastStreamScene);
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new CompositeDisposable();
        BroadcastService.Companion.getClass();
        InterfaceC1447900nfl interfaceC1447900nfl = ((C1454900nr3) BroadcastService.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1447900nfl, "<set-?>");
        this.b = interfaceC1447900nfl;
    }

    @Override // X.C0QKC, X.C0QKA
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC639050OvE interfaceC639050OvELJ = BroadcastLiveStreamPool.LJ();
        this.j = interfaceC639050OvELJ;
        Disposable disposableLJI = interfaceC639050OvELJ.LJI(new ALambdaS899S0100000_15(this, 16));
        if (disposableLJI != null) {
            RxUtilKt.LIZIZ(disposableLJI, this.i);
        }
    }
}
