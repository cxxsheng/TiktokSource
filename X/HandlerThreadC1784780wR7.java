package X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.ttm.player.DummySurface;
import com.ss.ttm.player.EGLSurfaceTexture;
import java.util.Locale;
import t.TimonTransmit;

/* renamed from: X.0wR7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class HandlerThreadC1784780wR7 extends TransmitHandlerThread implements Handler.Callback {
    public CallbackRunnable _d_p;
    public EGLSurfaceTexture b;
    public TransmitHandler c;
    public Error d;
    public RuntimeException e;
    public DummySurface f;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZLLL(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public HandlerThreadC1784780wR7() {
        super("dummySurface");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() {
        EGLSurfaceTexture eGLSurfaceTexture = this.b;
        if (eGLSurfaceTexture != null) {
            QmiHandler.removeCallbacks2(eGLSurfaceTexture.a, eGLSurfaceTexture);
            try {
                SurfaceTexture surfaceTexture = eGLSurfaceTexture.f;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    GLES20.glDeleteTextures(1, eGLSurfaceTexture.b, 0);
                }
                return;
            } finally {
                EGLDisplay eGLDisplay = eGLSurfaceTexture.c;
                if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                    EGLDisplay eGLDisplay2 = eGLSurfaceTexture.c;
                    EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                    EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
                }
                EGLSurface eGLSurface2 = eGLSurfaceTexture.e;
                if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(eGLSurfaceTexture.c, eGLSurfaceTexture.e);
                }
                EGLContext eGLContext = eGLSurfaceTexture.d;
                if (eGLContext != null) {
                    EGL14.eglDestroyContext(eGLSurfaceTexture.c, eGLContext);
                }
                EGL14.eglReleaseThread();
                eGLSurfaceTexture.c = null;
                eGLSurfaceTexture.d = null;
                eGLSurfaceTexture.e = null;
                eGLSurfaceTexture.f = null;
            }
        }
        throw null;
    }

    public final void LIZLLL(Message message) {
        int i = message.what;
        try {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                try {
                    LJFF();
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
            try {
                LJ(message.arg1);
                synchronized (this) {
                    notify();
                }
            } catch (Error e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.dum", "com_ss_ttm_player_DummySurface$DummySurfaceThread_fork_by_async_handleMessage", "java/lang/Error", ProfileManager.VERSION);
                this.d = e;
                synchronized (this) {
                    notify();
                }
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.dum", "com_ss_ttm_player_DummySurface$DummySurfaceThread_fork_by_async_handleMessage", "java/lang/RuntimeException", ProfileManager.VERSION);
                this.e = e2;
                synchronized (this) {
                    notify();
                }
            }
        } catch (Throwable th) {
            synchronized (this) {
                notify();
                throw th;
            }
        }
    }

    public final void LJ(int i) {
        EGLConfig eGLConfig;
        int[] iArr;
        int[] iArr2;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        EGLSurfaceTexture eGLSurfaceTexture = this.b;
        eGLSurfaceTexture.getClass();
        boolean z = false;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay != null) {
            int[] iArr3 = new int[2];
            if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr3, 0, iArr3, 1)) {
                eGLSurfaceTexture.c = eGLDisplayEglGetDisplay;
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                int[] iArr4 = new int[1];
                boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, EGLSurfaceTexture.g, 0, eGLConfigArr, 0, 1, iArr4, 0);
                if (zEglChooseConfig && iArr4[0] > 0 && (eGLConfig = eGLConfigArr[0]) != null) {
                    EGLDisplay eGLDisplay = eGLSurfaceTexture.c;
                    if (i == 0) {
                        iArr = new int[]{12440, 2, 12344};
                    } else {
                        iArr = new int[]{12440, 2, 12992, 1, 12344};
                    }
                    EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, iArr, 0);
                    if (eGLContextEglCreateContext != null) {
                        eGLSurfaceTexture.d = eGLContextEglCreateContext;
                        EGLDisplay eGLDisplay2 = eGLSurfaceTexture.c;
                        if (i == 1) {
                            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
                        } else {
                            if (i == 2) {
                                iArr2 = new int[]{12375, 1, 12374, 1, 12992, 1, 12344};
                            } else {
                                iArr2 = new int[]{12375, 1, 12374, 1, 12344};
                            }
                            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay2, eGLConfig, iArr2, 0);
                            if (eGLSurfaceEglCreatePbufferSurface == null) {
                                throw new EGLSurfaceTexture.GlException("eglCreatePbufferSurface failed", null);
                            }
                        }
                        if (EGL14.eglMakeCurrent(eGLDisplay2, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                            eGLSurfaceTexture.e = eGLSurfaceEglCreatePbufferSurface;
                            GLES20.glGenTextures(1, eGLSurfaceTexture.b, 0);
                            int iGlGetError = GLES20.glGetError();
                            if (iGlGetError == 0) {
                                SurfaceTexture surfaceTexture = new SurfaceTexture(eGLSurfaceTexture.b[0]);
                                eGLSurfaceTexture.f = surfaceTexture;
                                TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, eGLSurfaceTexture);
                                SurfaceTexture surfaceTexture2 = this.b.f;
                                surfaceTexture2.getClass();
                                if (i != 0) {
                                    z = true;
                                }
                                this.f = new DummySurface(this, surfaceTexture2, z);
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("glGenTextures failed. Error: ");
                            sb.append(Integer.toHexString(iGlGetError));
                            throw new EGLSurfaceTexture.GlException(StringBuilderCache.release(sb), null);
                        }
                        throw new EGLSurfaceTexture.GlException("eglMakeCurrent failed", null);
                    }
                    throw new EGLSurfaceTexture.GlException("eglCreateContext failed", null);
                }
                throw new EGLSurfaceTexture.GlException(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr4[0]), eGLConfigArr[0]), null);
            }
            throw new EGLSurfaceTexture.GlException("eglInitialize failed", null);
        }
        throw new EGLSurfaceTexture.GlException("eglGetDisplay failed", null);
    }
}
