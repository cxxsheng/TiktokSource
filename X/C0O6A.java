package X;

import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;

/* renamed from: X.0O6A, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O6A {
    public static final Integer[] LIZ = {1, 2, 4};

    public static final Animation LIZ(boolean z, boolean z2) {
        float f;
        if (z2) {
            f = 0.8f;
        } else {
            f = 1.2f;
        }
        if (z) {
            return new ScaleAnimation(f, 1.0f, f, 1.0f, 1, 0.5f, 1, 0.5f);
        }
        return new ScaleAnimation(1.0f, f, 1.0f, f, 1, 0.5f, 1, 0.5f);
    }
}
