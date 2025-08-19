package X;

import android.graphics.Shader;
import android.os.Build;

/* renamed from: X.1CIZ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CIZ {
    public static final Shader.TileMode LIZ(int i) {
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i == 3) {
            if (Build.VERSION.SDK_INT >= 31) {
                return C2232171CIa.LIZ.LIZIZ();
            }
            return Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }
}
