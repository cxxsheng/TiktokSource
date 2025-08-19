package X;

import android.os.Handler;
import android.util.Pair;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.02bJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C661402bJ {
    public static volatile C661402bJ LJI;
    public Executor LIZIZ;
    public boolean LIZJ;
    public final Handler LIZ = new Handler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    public final List<InterfaceC659002av> LJ = new ArrayList();
    public final List<InterfaceC658902au> LJFF = new ArrayList();
    public AbstractC660702bC LIZLLL = new C660802bD(false);

    public static C661402bJ LIZ() {
        if (LJI == null) {
            synchronized (C661402bJ.class) {
                if (LJI == null) {
                    LJI = new C661402bJ();
                }
            }
        }
        return LJI;
    }

    public final void LIZIZ(final int i, final InterfaceC661302bI interfaceC661302bI) {
        final AbstractC660702bC abstractC660702bC = this.LIZLLL;
        if (abstractC660702bC == null) {
            this.LIZ.postDelayed(new Runnable(i, interfaceC661302bI) { // from class: X.02bN
                public final /* synthetic */ InterfaceC661302bI a;

                {
                    this.a = interfaceC661302bI;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onResult(false);
                }
            }, 0L);
            return;
        }
        int i2 = abstractC660702bC.LIZJ;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    final Choreographer choreographer = Choreographer.getInstance();
                    if (choreographer == null) {
                        abstractC660702bC.LIZJ = 3;
                        LIZ().LIZ.postDelayed(new Runnable(i, interfaceC661302bI) { // from class: X.02bM
                            public final /* synthetic */ InterfaceC661302bI a;

                            {
                                this.a = interfaceC661302bI;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.onResult(false);
                            }
                        }, 0L);
                        return;
                    }
                    abstractC660702bC.LIZJ = 1;
                    if (!((LinkedList) abstractC660702bC.LIZIZ).contains(interfaceC661302bI)) {
                        ((LinkedList) abstractC660702bC.LIZIZ).add(interfaceC661302bI);
                    }
                    if (abstractC660702bC.LIZ) {
                        Runnable runnable = new Runnable() { // from class: X.02bG
                            @Override // java.lang.Runnable
                            public final void run() {
                                final AbstractC660702bC abstractC660702bC2 = abstractC660702bC;
                                final int i3 = i;
                                final Pair<C658702as, Boolean> pairLIZJ = abstractC660702bC2.LIZJ(i3, choreographer);
                                if (((Boolean) pairLIZJ.second).booleanValue()) {
                                    C661402bJ.LIZ().LIZ.postDelayed(new Runnable() { // from class: X.02bF
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            AbstractC660702bC abstractC660702bC3 = abstractC660702bC2;
                                            int i4 = i3;
                                            Pair pair = pairLIZJ;
                                            abstractC660702bC3.getClass();
                                            abstractC660702bC3.LIZIZ(i4, (C658702as) pair.first);
                                        }
                                    }, 0L);
                                }
                            }
                        };
                        Executor executor = LIZ().LIZIZ;
                        if (executor == null) {
                            ThreadMethodProxy.start(new PthreadThreadV2(runnable, "VInjector"));
                            return;
                        } else {
                            executor.execute(runnable);
                            return;
                        }
                    }
                    Pair<C658702as, Boolean> pairLIZJ = abstractC660702bC.LIZJ(i, choreographer);
                    if (!((Boolean) pairLIZJ.second).booleanValue()) {
                        return;
                    }
                    abstractC660702bC.LIZIZ(i, (C658702as) pairLIZJ.first);
                    return;
                }
                LIZ().LIZ.postDelayed(new Runnable(i, interfaceC661302bI) { // from class: X.02bL
                    public final /* synthetic */ InterfaceC661302bI a;

                    {
                        this.a = interfaceC661302bI;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.onResult(false);
                    }
                }, 0L);
                return;
            }
            LIZ().LIZ.postDelayed(new Runnable(i, interfaceC661302bI) { // from class: X.02bK
                public final /* synthetic */ InterfaceC661302bI a;

                {
                    this.a = interfaceC661302bI;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onResult(true);
                }
            }, 0L);
            return;
        }
        if (((LinkedList) abstractC660702bC.LIZIZ).contains(interfaceC661302bI)) {
            return;
        }
        ((LinkedList) abstractC660702bC.LIZIZ).add(interfaceC661302bI);
    }
}
