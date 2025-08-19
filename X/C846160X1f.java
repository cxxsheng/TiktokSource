package X;

import android.graphics.drawable.Drawable;

/* renamed from: X.0X1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846160X1f extends Drawable {
    public static final double LIZ = Math.cos(Math.toRadians(45.0d));
    public static final /* synthetic */ int LIZIZ = 0;

    public static float LIZ(float f, float f2, boolean z) {
        if (z) {
            return (float) ((f * 1.5f) + ((1.0d - LIZ) * f2));
        }
        return f * 1.5f;
    }
}
