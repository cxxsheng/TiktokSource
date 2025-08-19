package X;

import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wQ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784140wQ5 {
    public static final boolean LIZ;
    public static final float[] LIZIZ;

    static {
        boolean z;
        try {
            EGL14.eglGetCurrentContext();
            z = true;
        } catch (NoClassDefFoundError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.egl.mus86", "tessupegl1", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            z = false;
        }
        LIZ = z;
        float[] fArr = new float[16];
        LIZIZ = fArr;
        Matrix.setIdentityM(fArr, 0);
    }

    public static boolean LIZ(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": glError 0x");
            sb.append(Integer.toHexString(iGlGetError));
            StringBuilderCache.release(sb);
            return false;
        }
        return true;
    }

    public static int LIZJ(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("glCreateShader type=");
        sb.append(i);
        LIZ(StringBuilderCache.release(sb));
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            GLES20.glDeleteShader(iGlCreateShader);
            return 0;
        }
        return iGlCreateShader;
    }

    public static int LIZIZ(int i, int i2) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i3 = iArr[0];
        LIZ("glGenTextures");
        GLES20.glBindTexture(3553, i3);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        LIZ("loadImageTexture");
        GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        LIZ("loadImageTexture");
        return i3;
    }
}
