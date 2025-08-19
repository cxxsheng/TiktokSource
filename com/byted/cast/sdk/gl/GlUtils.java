package com.byted.cast.sdk.gl;

import android.opengl.EGL14;
import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class GlUtils {
    public static void checkEglError(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": EGL error: 0x");
        sb.append(Integer.toHexString(iEglGetError));
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public static void checkGlError(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 1285) {
            if (iGlGetError != 0 && iGlGetError != 1285) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(": glError 0x");
                sb.append(Integer.toHexString(iGlGetError));
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" error: GL_OUT_OF_MEMORY");
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }
}
