package X;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.State;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Dua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2275091Dua {
    public ViewGroup LIZ;
    public Runnable LIZIZ;

    public abstract void LIZIZ(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2, Runnable runnable, C2275201Dul c2275201Dul);

    public abstract void LIZLLL(C2275191Duk c2275191Duk, C2275191Duk c2275191Duk2, Runnable runnable, C2275201Dul c2275201Dul);

    public abstract void LJ(Class cls, Class cls2);

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0WUp, android.view.ViewTreeObserver$OnGlobalLayoutListener] */
    public static void LJFF(final View view, C2275201Dul c2275201Dul, final Runnable runnable) {
        if (view == view.getRootView()) {
            final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1e
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (!atomicBoolean.get()) {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), this);
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                    String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077070e1e.class.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predraw false ");
                    sb.append(strCheckClassName);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    OnPreDrawLancet.cancelCount++;
                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predraw false ");
                    sb2.append(strCheckClassName);
                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                        OnPreDrawLancet.cancelCount = 0;
                        int i = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i + 1;
                        if (i % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return false;
                }
            });
            final ?? r2 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WUp
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (viewTreeObserver.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(viewTreeObserver, this);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(view.getViewTreeObserver(), this);
                    }
                    atomicBoolean.set(false);
                    runnable.run();
                }
            };
            c2275201Dul.LIZIZ(new InterfaceC2275211Dum() { // from class: X.0WUq
                @Override // X.InterfaceC2275211Dum
                public final void onCancel() {
                    if (viewTreeObserver.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(viewTreeObserver, r2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeGlobalOnLayoutListener(view.getViewTreeObserver(), r2);
                    }
                    atomicBoolean.set(false);
                    runnable.run();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, r2);
            return;
        }
        throw new IllegalArgumentException("Need View.getRootView()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.1DuV, java.lang.Runnable] */
    public final void LIZ(final NavigationScene navigationScene, View view, final C2275191Duk c2275191Duk, final C2275191Duk c2275191Duk2, final C2275031DuU c2275031DuU, final Runnable runnable) {
        final boolean z;
        boolean z2;
        navigationScene.LLLIZZ(true);
        final ?? r10 = new Runnable() { // from class: X.1DuV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                navigationScene.LLLIZZ(false);
                runnable.run();
                Runnable runnable2 = this.c.LIZIZ;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        c2275031DuU.LIZIZ(new InterfaceC2275211Dum() { // from class: X.1Due
            @Override // X.InterfaceC2275211Dum
            public final void onCancel() {
                r10.run();
            }
        });
        final View view2 = c2275191Duk.LIZ;
        View view3 = c2275191Duk2.LIZ;
        if (view2.getWidth() != 0 && view2.getHeight() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (view3.getWidth() != 0 && view3.getHeight() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            LIZIZ(c2275191Duk, c2275191Duk2, r10, c2275031DuU.LIZJ());
            return;
        }
        final C2275201Dul c2275201DulLIZJ = c2275031DuU.LIZJ();
        LJFF(view, c2275201DulLIZJ, new Runnable() { // from class: X.1DuX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z3;
                if (!z) {
                    C2273811DsW.LJFF(view2);
                    view2.setVisibility(8);
                }
                C2275201Dul c2275201Dul = c2275201DulLIZJ;
                synchronized (c2275201Dul) {
                    z3 = c2275201Dul.LIZ;
                }
                if (!z3) {
                    this.h.LIZIZ(c2275191Duk, c2275191Duk2, r10, c2275031DuU.LIZJ());
                }
            }
        });
        if (!z) {
            this.LIZ.addView(view2);
            view2.setVisibility(0);
            view2.requestLayout();
        }
        if (z2) {
            return;
        }
        view3.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.1Dub, java.lang.Runnable] */
    public final void LIZJ(final NavigationScene navigationScene, View view, final C2275191Duk c2275191Duk, final C2275191Duk c2275191Duk2, final C2275031DuU c2275031DuU, final Runnable runnable) {
        final boolean z;
        boolean z2;
        final boolean z3;
        navigationScene.LLLIZZ(true);
        final View view2 = c2275191Duk.LIZ;
        View view3 = c2275191Duk2.LIZ;
        if (c2275191Duk.LIZIZ.value < State.VIEW_CREATED.value) {
            this.LIZ.getOverlay().add(view2);
        }
        final ?? r10 = new Runnable() { // from class: X.1Dub
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                navigationScene.LLLIZZ(false);
                if (c2275191Duk.LIZIZ.value < State.VIEW_CREATED.value) {
                    this.e.LIZ.getOverlay().remove(view2);
                }
                runnable.run();
                Runnable runnable2 = this.e.LIZIZ;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        };
        c2275031DuU.LIZIZ(new InterfaceC2275211Dum() { // from class: X.1Dud
            @Override // X.InterfaceC2275211Dum
            public final void onCancel() {
                r10.run();
            }
        });
        if (view2.getWidth() != 0 && view2.getHeight() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (view3.getWidth() != 0 && view3.getHeight() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (view2.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z && z2) {
            LIZLLL(c2275191Duk, c2275191Duk2, r10, c2275031DuU.LIZJ());
            return;
        }
        final C2275201Dul c2275201DulLIZJ = c2275031DuU.LIZJ();
        LJFF(view, c2275201DulLIZJ, new Runnable() { // from class: X.1DuY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z4;
                if (!z) {
                    view2.setVisibility(8);
                }
                C2275201Dul c2275201Dul = c2275201DulLIZJ;
                synchronized (c2275201Dul) {
                    z4 = c2275201Dul.LIZ;
                }
                if (!z4) {
                    this.i.LIZLLL(c2275191Duk, c2275191Duk2, r10, c2275031DuU.LIZJ());
                } else {
                    if (z || !z3) {
                        return;
                    }
                    view2.setVisibility(0);
                }
            }
        });
        if (!z) {
            view2.setVisibility(0);
            view2.requestLayout();
        }
        if (z2) {
            return;
        }
        view3.requestLayout();
    }
}
