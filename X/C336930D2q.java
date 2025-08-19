package X;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import java.lang.ref.WeakReference;

/* renamed from: X.0D2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336930D2q {
    public static WeakReference<View> LIZ;

    public static View LIZIZ() {
        WeakReference<View> weakReference = LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static void LIZ() {
        LottieAnimationView lottieAnimationView;
        WeakReference<View> weakReference = LIZ;
        View view = null;
        if (weakReference != null) {
            view = weakReference.get();
        }
        if ((view instanceof ECLottieAnimationView) && (lottieAnimationView = (LottieAnimationView) view) != null) {
            lottieAnimationView.clearAnimation();
            lottieAnimationView.playAnimation();
        }
    }
}
