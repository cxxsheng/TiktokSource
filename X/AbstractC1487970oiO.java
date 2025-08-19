package X;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1487970oiO {
    public final float LIZ;
    public final Paint LIZIZ;
    public boolean LIZJ;

    public AbstractC1487970oiO(Paint paint, float f) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        this.LIZ = f;
        this.LIZIZ = paint;
    }

    public static LinearGradient LIZ(float f, float f2, boolean z) {
        int[] iArr;
        if (z) {
            iArr = new int[]{ViewCompat.MEASURED_STATE_MASK, 0};
        } else {
            iArr = new int[]{0, ViewCompat.MEASURED_STATE_MASK};
        }
        return new LinearGradient(0.0f, f, 0.0f, f2, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }
}
