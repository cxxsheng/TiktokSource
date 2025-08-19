package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.1INP, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1INP extends C1INV {
    public static final Interpolator LIZLLL = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final FastOutLinearInInterpolator LJ = new FastOutLinearInInterpolator();
    public static final Interpolator LJFF = new DecelerateInterpolator();

    public static WindowInsetsAnimationCompat.Callback LJIIIZ(View view) {
        Object tag = view.getTag(R.id.zzz);
        if (tag instanceof C1INQ) {
            return ((C1INQ) tag).LIZ;
        }
        return null;
    }

    public static WindowInsets LJIIIIZZ(View view, WindowInsets windowInsets) {
        if (view.getTag(R.id.zy9) != null) {
            return windowInsets;
        }
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void LJ(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        WindowInsetsAnimationCompat.Callback callbackLJIIIZ = LJIIIZ(view);
        if (callbackLJIIIZ != null) {
            callbackLJIIIZ.onEnd(windowInsetsAnimationCompat);
            if (callbackLJIIIZ.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                LJ(viewGroup.getChildAt(i), windowInsetsAnimationCompat);
            }
        }
    }

    public C1INP(int i, Interpolator interpolator, long j) {
        super(interpolator, j);
    }

    public static void LJI(View view, WindowInsetsCompat windowInsetsCompat, List<WindowInsetsAnimationCompat> list) {
        WindowInsetsAnimationCompat.Callback callbackLJIIIZ = LJIIIZ(view);
        if (callbackLJIIIZ != null) {
            windowInsetsCompat = callbackLJIIIZ.onProgress(windowInsetsCompat, list);
            if (callbackLJIIIZ.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                LJI(viewGroup.getChildAt(i), windowInsetsCompat, list);
            }
        }
    }

    public static void LJII(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        WindowInsetsAnimationCompat.Callback callbackLJIIIZ = LJIIIZ(view);
        if (callbackLJIIIZ != null) {
            callbackLJIIIZ.onStart(windowInsetsAnimationCompat, boundsCompat);
            if (callbackLJIIIZ.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                LJII(viewGroup.getChildAt(i), windowInsetsAnimationCompat, boundsCompat);
            }
        }
    }

    public static void LJFF(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsets windowInsets, boolean z) {
        WindowInsetsAnimationCompat.Callback callbackLJIIIZ = LJIIIZ(view);
        if (callbackLJIIIZ != null) {
            callbackLJIIIZ.mDispachedInsets = windowInsets;
            if (!z) {
                callbackLJIIIZ.onPrepare(windowInsetsAnimationCompat);
                if (callbackLJIIIZ.getDispatchMode() == 0) {
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                LJFF(viewGroup.getChildAt(i), windowInsetsAnimationCompat, windowInsets, z);
            }
        }
    }
}
