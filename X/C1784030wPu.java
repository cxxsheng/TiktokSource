package X;

import O.O;
import android.opengl.EGL14;
import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784030wPu {
    public static int LIZ(int i, int i2) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        LIZLLL("glCreateProgram");
        GLES20.glAttachShader(iGlCreateProgram, i);
        LIZLLL("glAttachShader");
        GLES20.glAttachShader(iGlCreateProgram, i2);
        LIZLLL("glAttachShader");
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return iGlCreateProgram;
        }
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public static int LIZIZ(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("glCreateShader type=");
        sb.append(i);
        LIZLLL(StringBuilderCache.release(sb));
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public static void LIZJ(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        new StringBuilder();
        throw new RuntimeException(O.C(str, ": EGL error: 0x", Integer.toHexString(iEglGetError)));
    }

    public static void LIZLLL(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        new StringBuilder();
        throw new RuntimeException(O.C(str, ": glError ", Integer.toHexString(iGlGetError)));
    }
}
