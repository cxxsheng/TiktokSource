package com.bytedance.android.live.broadcast.live.streampage;

import X.C0PH9;
import X.C0QCN;
import X.C0QJP;
import X.C0QJW;
import X.C1454900nr3;
import X.C637880OtL;
import X.InterfaceC1433510nIY;
import X.InterfaceC639050OvE;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.view.SurfaceView;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BroadcastEffectProxyManager implements C0QJP {
    public final BroadcastRoomMediaCorePath a;
    public C0QCN b;
    public EffectLiveBroadcastActivityProxy c;
    public C0QJW d;
    public InterfaceC639450Ovs e;
    public C0PH9 f;
    public boolean g;
    public final CompositeDisposable h;

    public final EffectLiveBroadcastActivityProxy LIZJ() {
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.c;
        if (effectLiveBroadcastActivityProxy != null) {
            return effectLiveBroadcastActivityProxy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEffectLiveBroadcastActivityProxy");
        return null;
    }

    @Override // X.C0QJP
    public final void onDestroy() {
        this.h.clear();
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ = LIZJ();
        if (effectLiveBroadcastActivityProxyLIZJ != null) {
            effectLiveBroadcastActivityProxyLIZJ.LJII();
        }
    }

    @Override // X.C0QJP
    public final void LIZIZ(SurfaceView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public BroadcastEffectProxyManager(BroadcastRoomMediaCorePath broadcastRoomMediaCorePath) {
        Intrinsics.checkNotNullParameter(broadcastRoomMediaCorePath, "broadcastRoomMediaCorePath");
        this.a = broadcastRoomMediaCorePath;
        this.h = new CompositeDisposable();
        BroadcastService.Companion.getClass();
        this.b = ((C1454900nr3) BroadcastService.diComponent).LIZ().LIZ.LJIIJ.get();
    }

    @Override // X.C0QJP
    public final void LIZ(InterfaceC639050OvE controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        final InterfaceC639450Ovs liveStream = controller.getLiveStream();
        if (liveStream == null) {
            return;
        }
        this.e = liveStream;
        IAudioFilterManager audioFilterMgr = liveStream.getAudioFilterMgr();
        if (audioFilterMgr != null) {
            EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ = LIZJ();
            effectLiveBroadcastActivityProxyLIZJ.getClass();
            effectLiveBroadcastActivityProxyLIZJ.e = audioFilterMgr;
        }
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ2 = LIZJ();
        effectLiveBroadcastActivityProxyLIZJ2.getClass();
        effectLiveBroadcastActivityProxyLIZJ2.c = liveStream;
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ3 = LIZJ();
        InterfaceC1433510nIY interfaceC1433510nIY = new InterfaceC1433510nIY() { // from class: X.0QJU
            @Override // X.InterfaceC1433510nIY
            public final void LIZ(int i) {
                liveStream.sendEffectMsg(50, i, 0, "");
            }

            @Override // X.InterfaceC1433510nIY
            public final void showFilterName(String str, boolean z) {
                C0QJW c0qjw = this.d;
                if (c0qjw != null) {
                    c0qjw.showFilterName(str, z);
                }
            }
        };
        effectLiveBroadcastActivityProxyLIZJ3.getClass();
        effectLiveBroadcastActivityProxyLIZJ3.d = interfaceC1433510nIY;
    }

    @Override // X.C0QJP
    public final void LJJLIIIJJIZ(C0PH9 delegate) {
        C637880OtL c637880OtLLIZLLL;
        Observable<Integer> observableLJFF;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f = delegate;
        InterfaceC639050OvE interfaceC639050OvE = this.a.j;
        if (interfaceC639050OvE != null && (c637880OtLLIZLLL = interfaceC639050OvE.LIZLLL()) != null && (observableLJFF = c637880OtLLIZLLL.LJFF()) != null && (disposableSubscribe = observableLJFF.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 14), 9))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
    }
}
