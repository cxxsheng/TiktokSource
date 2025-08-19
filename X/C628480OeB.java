package X;

import android.opengl.EGL14;
import android.opengl.GLES20;
import android.util.AndroidRuntimeException;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0OeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628480OeB {
    public static void LIZ() {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            if (EGL14.eglGetCurrentDisplay() != EGL14.EGL_NO_DISPLAY) {
                if (EGL14.eglGetCurrentContext() != EGL14.EGL_NO_CONTEXT) {
                    int iGlGetError = GLES20.glGetError();
                    if (iGlGetError == 0) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GLES error:");
                    sb.append("clearAllGLError");
                    sb.append(" (code :");
                    sb.append(iGlGetError);
                    sb.append(")");
                    throw new AndroidRuntimeException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Bad EGL context:");
                sb2.append("clearAllGLError");
                throw new AndroidRuntimeException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Bad EGL display:");
            sb3.append("clearAllGLError");
            throw new AndroidRuntimeException(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("EGL error: ");
        sb4.append("clearAllGLError");
        sb4.append(" (code :");
        sb4.append(iEglGetError);
        sb4.append(")");
        throw new AndroidRuntimeException(StringBuilderCache.release(sb4));
    }

    public static void LIZIZ(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": GLES20 error: ");
        sb.append(iGlGetError);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static int LIZJ(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        GLES20.glBindTexture(i, i2);
        float f = 9729;
        GLES20.glTexParameterf(i, 10241, f);
        GLES20.glTexParameterf(i, 10240, f);
        GLES20.glTexParameterf(i, 10242, 33071.0f);
        GLES20.glTexParameterf(i, 10243, 33071.0f);
        GLES20.glPixelStorei(3317, 2);
        LIZIZ("generateTexture");
        return i2;
    }
}
