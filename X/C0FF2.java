package X;

import android.graphics.Shader;

/* renamed from: X.0FF2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FF2 {
    public static final C0F22 LIZ(C1CI6 c1ci6) {
        Shader shader = c1ci6.LIZ;
        if (shader == null) {
            if (c1ci6.LIZJ != 0) {
                if (shader == null) {
                    return new C0F4U(C0FB9.LIZIZ(c1ci6.LIZJ));
                }
            } else {
                return null;
            }
        }
        return new C0FEG(shader);
    }
}
