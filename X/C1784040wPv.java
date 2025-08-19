package X;

import android.opengl.GLES20;

/* renamed from: X.0wPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784040wPv {
    public static int LIZ(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            GLES20.glCompileShader(iGlCreateShader);
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            if (iArr[0] != 1) {
                C1784050wPw.LIZIZ("BXGLUtils");
                GLES20.glDeleteShader(iGlCreateShader);
                return 0;
            }
            return iGlCreateShader;
        }
        return iGlCreateShader;
    }
}
