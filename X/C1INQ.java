package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import androidx.core.graphics.Insets;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Collections;
import java.util.Objects;
import t.TimonTransmit;

/* renamed from: X.1INQ, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1INQ implements View.OnApplyWindowInsetsListener {
    public final WindowInsetsAnimationCompat.Callback LIZ;
    public WindowInsetsCompat LIZIZ;

    public C1INQ(View view, WindowInsetsAnimationCompat.Callback callback) {
        WindowInsetsCompat windowInsetsCompatLIZ;
        this.LIZ = callback;
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets != null) {
            windowInsetsCompatLIZ = new C1INY(rootWindowInsets).LIZ();
        } else {
            windowInsetsCompatLIZ = null;
        }
        this.LIZIZ = windowInsetsCompatLIZ;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.LIZIZ = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
            return C1INP.LJIIIIZZ(view, windowInsets);
        }
        final WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
        if (this.LIZIZ == null) {
            this.LIZIZ = ViewCompat.getRootWindowInsets(view);
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = windowInsetsCompat;
            return C1INP.LJIIIIZZ(view, windowInsets);
        }
        WindowInsetsAnimationCompat.Callback callbackLJIIIZ = C1INP.LJIIIZ(view);
        if (callbackLJIIIZ != null && Objects.equals(callbackLJIIIZ.mDispachedInsets, windowInsets)) {
            return C1INP.LJIIIIZZ(view, windowInsets);
        }
        WindowInsetsCompat windowInsetsCompat2 = this.LIZIZ;
        int i = 1;
        final int i2 = 0;
        do {
            if (!windowInsetsCompat.getInsets(i).equals(windowInsetsCompat2.getInsets(i))) {
                i2 |= i;
            }
            i <<= 1;
        } while (i <= 256);
        if (i2 == 0) {
            return C1INP.LJIIIIZZ(view, windowInsets);
        }
        final WindowInsetsCompat windowInsetsCompat3 = this.LIZIZ;
        if ((i2 & 8) != 0) {
            if (windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom > windowInsetsCompat3.getInsets(WindowInsetsCompat.Type.ime()).bottom) {
                interpolator = C1INP.LIZLLL;
            } else {
                interpolator = C1INP.LJ;
            }
        } else {
            interpolator = C1INP.LJFF;
        }
        final WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(i2, interpolator, 160L);
        windowInsetsAnimationCompat.LIZ.LIZLLL(0.0f);
        final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.LIZ.LIZ());
        Insets insets = windowInsetsCompat.getInsets(i2);
        Insets insets2 = windowInsetsCompat3.getInsets(i2);
        final WindowInsetsAnimationCompat.BoundsCompat boundsCompat = new WindowInsetsAnimationCompat.BoundsCompat(Insets.LIZIZ(Math.min(insets.left, insets2.left), Math.min(insets.top, insets2.top), Math.min(insets.right, insets2.right), Math.min(insets.bottom, insets2.bottom)), Insets.LIZIZ(Math.max(insets.left, insets2.left), Math.max(insets.top, insets2.top), Math.max(insets.right, insets2.right), Math.max(insets.bottom, insets2.bottom)));
        C1INP.LJFF(view, windowInsetsAnimationCompat, windowInsets, false);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1INR
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                windowInsetsAnimationCompat.LIZ.LIZLLL(valueAnimator.getAnimatedFraction());
                WindowInsetsCompat windowInsetsCompat4 = windowInsetsCompat;
                WindowInsetsCompat windowInsetsCompat5 = windowInsetsCompat3;
                float fLIZJ = windowInsetsAnimationCompat.LIZ.LIZJ();
                int i3 = i2;
                Interpolator interpolator2 = C1INP.LIZLLL;
                C1INY c1iny = new C1INY(windowInsetsCompat4);
                int i4 = 1;
                do {
                    if ((i3 & i4) == 0) {
                        c1iny.LIZ.LIZJ(i4, windowInsetsCompat4.getInsets(i4));
                    } else {
                        Insets insets3 = windowInsetsCompat4.getInsets(i4);
                        Insets insets4 = windowInsetsCompat5.getInsets(i4);
                        float f = 1.0f - fLIZJ;
                        c1iny.LIZ.LIZJ(i4, WindowInsetsCompat.insetInsets(insets3, (int) (((insets3.left - insets4.left) * f) + 0.5d), (int) (((insets3.top - insets4.top) * f) + 0.5d), (int) (((insets3.right - insets4.right) * f) + 0.5d), (int) (((insets3.bottom - insets4.bottom) * f) + 0.5d)));
                    }
                    i4 <<= 1;
                } while (i4 <= 256);
                C1INP.LJI(view, c1iny.LIZ(), Collections.singletonList(windowInsetsAnimationCompat));
            }
        });
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1INS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                windowInsetsAnimationCompat.LIZ.LIZLLL(1.0f);
                C1INP.LJ(view, windowInsetsAnimationCompat);
            }
        });
        OneShotPreDrawListener.add(view, new Runnable() { // from class: X.1INU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1INP.LJII(view, windowInsetsAnimationCompat, boundsCompat);
                duration.start();
            }
        });
        this.LIZIZ = windowInsetsCompat;
        return C1INP.LJIIIIZZ(view, windowInsets);
    }
}
