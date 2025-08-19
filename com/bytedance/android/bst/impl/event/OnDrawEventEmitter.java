package com.bytedance.android.bst.impl.event;

import X.AbstractC2304601F2p;
import X.C1F30;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.event.HighFrequencyDrawEvent;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class OnDrawEventEmitter extends AbstractC2304601F2p {
    public ViewTreeObserver LIZ;
    public ViewTreeObserver.OnDrawListener LIZIZ;
    public boolean LIZJ;
    public ImpreciseTimer LIZLLL;
    public Pipeline LJ;

    @Override // X.AbstractC2304601F2p
    public final void LIZJ() {
        ViewTreeObserver.OnDrawListener onDrawListener;
        if (this.LIZJ) {
            ViewTreeObserver viewTreeObserver = this.LIZ;
            if (viewTreeObserver != null && viewTreeObserver.isAlive() && (onDrawListener = this.LIZIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, onDrawListener);
                return;
            }
            return;
        }
        ImpreciseTimer impreciseTimer = this.LIZLLL;
        if (impreciseTimer == null) {
            return;
        }
        impreciseTimer.LIZ = false;
    }

    @Override // X.AbstractC2304601F2p
    public final void LIZ(Pipeline pipeline) {
        this.LJ = pipeline;
        PageConfig pageConfig = pipeline.LJIIJJI;
        if (pageConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageConfig");
        }
        this.LIZJ = pageConfig.getUseHighFrequencyDrawEvent();
    }

    @Override // X.AbstractC2304601F2p
    public final void LIZIZ(ViewTreeObserver viewTreeObserver, final C1F30 c1f30) {
        if (this.LIZJ) {
            if (viewTreeObserver.isAlive()) {
                this.LIZ = viewTreeObserver;
                this.LIZIZ = new ViewTreeObserver.OnDrawListener() { // from class: X.1F2u
                    @Override // android.view.ViewTreeObserver.OnDrawListener
                    public final void onDraw() {
                        c1f30.LIZ(new HighFrequencyDrawEvent());
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, this.LIZIZ);
                return;
            }
            return;
        }
        Pipeline pipeline = this.LJ;
        if (pipeline == null) {
            return;
        }
        ImpreciseTimer impreciseTimer = new ImpreciseTimer(pipeline, SettingsManager.LIZJ.LJIIIIZZ() * 100, new ALambdaS881S0100000_50(c1f30, 25));
        this.LIZLLL = impreciseTimer;
        if (impreciseTimer.LIZ) {
            return;
        }
        impreciseTimer.LIZ = true;
        impreciseTimer.LIZ();
    }
}
