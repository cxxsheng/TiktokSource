package X;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0OeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628490OeC {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final void LIZIZ() {
        int i = this.LIZ;
        if (i > 0) {
            GLES20.glBindFramebuffer(36160, i);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{this.LIZ}, 0);
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BUG! glDeleteFramebuffers fail with ");
                sb.append(iGlGetError);
                ALogger.e("GLTextureFrameBuffer", StringBuilderCache.release(sb), null);
            }
        }
        int i2 = this.LIZIZ;
        if (i2 > 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.LIZIZ = 0;
            int iGlGetError2 = GLES20.glGetError();
            if (iGlGetError2 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BUG! glDeleteTextures fail with ");
                sb2.append(iGlGetError2);
                ALogger.e("GLTextureFrameBuffer", StringBuilderCache.release(sb2), null);
            }
        }
        this.LIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
    }

    public C628490OeC() {
        String strRelease;
        String strRelease2;
        EGLContext eGLContextEglGetCurrentContext;
        try {
            this.LIZIZ = C628480OeB.LIZJ(3553);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.vid.buf.glt2", "ctex", "java/lang/Exception", ProfileManager.VERSION);
            if (e.getMessage() == null) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception:");
                sb.append(e.getMessage());
                strRelease = StringBuilderCache.release(sb);
            }
            this.LIZIZ = -1;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            String name = threadCurrentThread != null ? threadCurrentThread.getName() : "";
            try {
                eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.vid.buf.glt2", "ctex", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("some error occurs:");
                sb2.append(e2.getCause());
                ALogger.i("OpenGL", StringBuilderCache.release(sb2));
            }
            if (eGLContextEglGetCurrentContext != null) {
                long nativeHandle = eGLContextEglGetCurrentContext.getNativeHandle();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(eGLContextEglGetCurrentContext);
                sb3.append(" handle ");
                sb3.append(nativeHandle);
                strRelease2 = StringBuilderCache.release(sb3);
            } else {
                strRelease2 = "none";
            }
            String str = String.format("[thread:%s context info:%s] create texture failed:%s", strRelease2, name, Log.getStackTraceString(new Throwable()));
            ALogger.i("OpenGL", str);
            int iGlGetError = GLES20.glGetError();
            int i = 0;
            while (iGlGetError != 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(", error code:");
                sb4.append(iGlGetError);
                strRelease = StringBuilderCache.release(sb4);
                iGlGetError = GLES20.glGetError();
                i++;
                if (i >= 10) {
                    break;
                }
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append(", [opengl errors:");
            sb5.append(strRelease);
            sb5.append("],loopCount:");
            sb5.append(i);
            ALogger.e("OpenGL", StringBuilderCache.release(sb5), null);
        }
        if (this.LIZIZ == -1) {
            this.LIZIZ = C628480OeB.LIZJ(3553);
        }
        this.LIZJ = 0;
        this.LIZLLL = 0;
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        this.LIZ = iArr[0];
    }

    public final void LIZ(int i, int i2) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.LIZIZ);
        GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
        C628480OeB.LIZIZ("GlTextureFrameBuffer setSize");
    }
}
