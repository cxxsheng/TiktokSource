package X;

import Y.ACallableS114S0200000_19;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091440eOp {
    public static final /* synthetic */ int LJIIIZ = 0;
    public Window LIZ;
    public View LIZIZ;
    public final C1091460eOr LIZJ;
    public boolean LIZLLL;
    public Drawable LJ;
    public Task<Object> LJFF;
    public final ViewTreeObserverOnDrawListenerC1091470eOs LJI;
    public final C1091210eOS LJII;
    public final C1091450eOq LJIIIIZZ;

    public final void LIZJ() {
        Window window;
        WindowManager windowManager;
        View view = this.LIZIZ;
        if (view != null && Build.VERSION.SDK_INT >= 31 && (window = this.LIZ) != null && (windowManager = window.getWindowManager()) != null && windowManager.isCrossWindowBlurEnabled()) {
            this.LJFF = Task.callInBackground(new ACallableS114S0200000_19(view, this, 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r3 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable LIZIZ() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1091440eOp.LIZIZ():android.graphics.drawable.Drawable");
    }

    public final void LIZ(FragmentActivity activity) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.LIZ != null && Build.VERSION.SDK_INT >= 31) {
            activity.getLifecycle().addObserver(this.LJII);
            Window window = this.LIZ;
            if (window != null && (windowManager = window.getWindowManager()) != null) {
                windowManager.addCrossWindowBlurEnabledListener(this.LJIIIIZZ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0eOs] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eOS] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0eOq] */
    public C1091440eOp(Window window, View view, C1091460eOr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = window;
        this.LIZIZ = view;
        this.LIZJ = config;
        this.LJI = new ViewTreeObserver.OnDrawListener() { // from class: X.0eOs
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                C1091440eOp c1091440eOp = this.a;
                View view2 = c1091440eOp.LIZIZ;
                if (view2 != null && c1091440eOp.LJFF == null && c1091440eOp.LJ != null && !Intrinsics.areEqual(view2.getBackground(), this.a.LJ)) {
                    this.a.LIZJ();
                }
            }
        };
        this.LJII = new ByteXGenericLifecycleObserver() { // from class: X.0eOS
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                View view2;
                ViewTreeObserver viewTreeObserver;
                C1091440eOp c1091440eOp = this.a;
                if (c1091440eOp.LIZLLL && (view2 = c1091440eOp.LIZIZ) != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, this.a.LJI);
                }
            }
        };
        this.LJIIIIZZ = new Consumer() { // from class: X.0eOq
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C1091440eOp c1091440eOp;
                View view2;
                C1091440eOp c1091440eOp2;
                View view3;
                Drawable background = null;
                if (((Boolean) obj).booleanValue()) {
                    C1091440eOp c1091440eOp3 = this.LIZ;
                    if (c1091440eOp3.LIZLLL) {
                        View view4 = c1091440eOp3.LIZIZ;
                        if (view4 != null) {
                            background = view4.getBackground();
                        }
                        if (!Intrinsics.areEqual(background, this.LIZ.LIZJ.LJFF) && (view3 = (c1091440eOp2 = this.LIZ).LIZIZ) != null) {
                            view3.setBackground(c1091440eOp2.LIZJ.LJFF);
                            return;
                        }
                        return;
                    }
                    c1091440eOp3.LIZJ();
                    return;
                }
                C1091440eOp c1091440eOp4 = this.LIZ;
                c1091440eOp4.LIZLLL = false;
                View view5 = c1091440eOp4.LIZIZ;
                if (view5 != null) {
                    background = view5.getBackground();
                }
                if (Intrinsics.areEqual(background, this.LIZ.LIZJ.LJFF) || (view2 = (c1091440eOp = this.LIZ).LIZIZ) == null) {
                    return;
                }
                view2.setBackground(c1091440eOp.LIZJ.LJFF);
            }
        };
    }
}
