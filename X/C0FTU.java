package X;

import android.os.Build;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0FTU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTU extends WindowInsetsAnimationCompat.Callback implements Runnable, OnApplyWindowInsetsListener, View.OnAttachStateChangeListener {
    public CallbackRunnable _d_p;
    public final C0FTT a;
    public boolean b;
    public boolean c;
    public WindowInsetsCompat d;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b) {
            this.b = false;
            this.c = false;
            WindowInsetsCompat windowInsetsCompat = this.d;
            if (windowInsetsCompat != null) {
                this.a.LIZIZ(windowInsetsCompat);
                C0FTT.LIZ(this.a, windowInsetsCompat);
                this.d = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    public C0FTU(C0FTT c0ftt) {
        super(!c0ftt.LJIIZILJ ? 1 : 0);
        this.a = c0ftt;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void onPrepare(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.b = true;
        this.c = true;
        super.onPrepare(windowInsetsAnimationCompat);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void onEnd(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.b = false;
        this.c = false;
        WindowInsetsCompat windowInsetsCompat = this.d;
        if (windowInsetsAnimationCompat.LIZ.LIZ() != 0 && windowInsetsCompat != null) {
            this.a.LIZIZ(windowInsetsCompat);
            this.a.LJIILL.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime())));
            C0FTT.LIZ(this.a, windowInsetsCompat);
        }
        this.d = null;
        super.onEnd(windowInsetsAnimationCompat);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        this.b = false;
        super.onStart(windowInsetsAnimationCompat, boundsCompat);
        return boundsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list) {
        C0FTT.LIZ(this.a, windowInsetsCompat);
        if (this.a.LJIIZILJ) {
            return WindowInsetsCompat.CONSUMED;
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        this.d = windowInsetsCompat;
        this.a.LJIILL.LJFF(C0FTO.LIZIZ(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime())));
        if (this.b) {
            if (Build.VERSION.SDK_INT == 30) {
                TimonTransmit.android_view_View_post(view, this);
            }
        } else if (!this.c) {
            this.a.LIZIZ(windowInsetsCompat);
            C0FTT.LIZ(this.a, windowInsetsCompat);
        }
        if (this.a.LJIIZILJ) {
            return WindowInsetsCompat.CONSUMED;
        }
        return windowInsetsCompat;
    }
}
