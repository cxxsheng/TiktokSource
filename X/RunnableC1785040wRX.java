package X;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import t.TimonTransmit;

/* renamed from: X.0wRX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1785040wRX implements Runnable, SurfaceTexture.OnFrameAvailableListener {
    public CallbackRunnable _d_p;
    public Object a;
    public Object b;
    public C1785100wRd c;
    public C1785150wRi d;
    public final TransmitThread e;
    public HandlerC1785030wRW f;
    public final List<C1785050wRY> g;
    public C1784530wQi h;
    public C1784520wQh i;
    public C1785060wRZ j;
    public C1785060wRZ k;
    public float[] l;

    /* renamed from: m, reason: collision with root package name */
    public int f3753m;
    public int n;
    public boolean o;
    public final Object p;
    public int q;
    public final float[] r;
    public Pair<Float, Float> s;

    public final void LJFF() {
        sendEmptyMessage(8);
        synchronized (this.p) {
            while (this.o) {
                try {
                    this.p.wait(10L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.egl.mus6", "wathexi", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0wRW
            public final WeakReference<RunnableC1785040wRX> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.r = new WeakReference<>(this);
            }

            public final void LJI(Message message) {
                RunnableC1785040wRX runnableC1785040wRX = this.r.get();
                if (runnableC1785040wRX == null) {
                    return;
                }
                switch (message.what) {
                    case 1:
                        runnableC1785040wRX.LIZJ(message.obj);
                        return;
                    case 2:
                        Object obj = message.obj;
                        if (obj != null) {
                            InterfaceC1785170wRk interfaceC1785170wRk = (InterfaceC1785170wRk) obj;
                            if (runnableC1785040wRX.q == 4) {
                                if (runnableC1785040wRX.i == null) {
                                    C1784520wQh c1784520wQh = new C1784520wQh();
                                    runnableC1785040wRX.i = c1784520wQh;
                                    if (!c1784520wQh.LIZLLL(runnableC1785040wRX.n, runnableC1785040wRX.f3753m) && runnableC1785040wRX.q != 3) {
                                        runnableC1785040wRX.LJI();
                                        runnableC1785040wRX.q = 3;
                                    }
                                }
                                if (runnableC1785040wRX.i != null && runnableC1785040wRX.b != null) {
                                    Matrix.setIdentityM(runnableC1785040wRX.r, 0);
                                    C1784520wQh c1784520wQh2 = runnableC1785040wRX.i;
                                    int iLock = interfaceC1785170wRk.lock();
                                    float[] fArr = runnableC1785040wRX.r;
                                    if (c1784520wQh2.LJIIIZ) {
                                        GLES20.glClear(16640);
                                        GLES20.glUseProgram(c1784520wQh2.LIZJ);
                                        GLES20.glActiveTexture(33984);
                                        GLES20.glBindTexture(3553, iLock);
                                        c1784520wQh2.LIZIZ();
                                        int i = c1784520wQh2.LJFF;
                                        float[] fArr2 = C1784140wQ5.LIZIZ;
                                        GLES20.glUniformMatrix4fv(i, 1, false, fArr2, 0);
                                        if (fArr == null) {
                                            fArr = fArr2;
                                        }
                                        GLES20.glUniformMatrix4fv(c1784520wQh2.LJI, 1, false, fArr, 0);
                                        GLES20.glUniform1i(c1784520wQh2.LJII, 0);
                                        GLES20.glViewport(0, 0, c1784520wQh2.LIZ * 2, c1784520wQh2.LIZIZ * 2);
                                        GLES20.glDrawArrays(5, 0, 4);
                                        GLES20.glDisableVertexAttribArray(0);
                                        GLES20.glDisableVertexAttribArray(1);
                                        GLES20.glBindBuffer(34962, 0);
                                        GLES20.glBindTexture(3553, 0);
                                    }
                                    interfaceC1785170wRk.unlock();
                                    C1785150wRi c1785150wRi = runnableC1785040wRX.d;
                                    long jNanoTime = System.nanoTime();
                                    C1785100wRd c1785100wRd = c1785150wRi.LIZ;
                                    c1785100wRd.LIZ.LIZIZ(jNanoTime, c1785150wRi.LIZIZ);
                                    C1785150wRi c1785150wRi2 = runnableC1785040wRX.d;
                                    C1785100wRd c1785100wRd2 = c1785150wRi2.LIZ;
                                    c1785100wRd2.LIZ.LJ(c1785150wRi2.LIZIZ);
                                }
                            }
                            interfaceC1785170wRk.decRef();
                            return;
                        }
                        synchronized (runnableC1785040wRX.g) {
                            while (!((ArrayList) runnableC1785040wRX.g).isEmpty()) {
                                runnableC1785040wRX.LJ((C1785050wRY) ((ArrayList) runnableC1785040wRX.g).remove(0));
                            }
                        }
                        return;
                    case 3:
                        runnableC1785040wRX.LIZLLL((Message) message.obj, message.arg1, message.arg2);
                        return;
                    case 4:
                        if (runnableC1785040wRX.q == 3) {
                            return;
                        }
                        runnableC1785040wRX.LJI();
                        runnableC1785040wRX.q = 3;
                        return;
                    case 5:
                        try {
                            runnableC1785040wRX.LIZJ(runnableC1785040wRX.a);
                            runnableC1785040wRX.q = 4;
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv14.egl.mus6", "hst", "java/lang/Throwable", ProfileManager.VERSION);
                            runnableC1785040wRX.q = 5;
                            try {
                                runnableC1785040wRX.LJI();
                                return;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.liv14.egl.mus6", "hst", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                                return;
                            }
                        }
                    case 6:
                        if (runnableC1785040wRX.q != 4) {
                            return;
                        }
                        runnableC1785040wRX.q = 2;
                        return;
                    case 7:
                        if (runnableC1785040wRX.q != 2) {
                            return;
                        }
                        runnableC1785040wRX.q = 4;
                        return;
                    case 8:
                        if (runnableC1785040wRX.q != 3) {
                            runnableC1785040wRX.LJI();
                            runnableC1785040wRX.q = 3;
                        }
                        ThreadMethodProxy.quit(Looper.myLooper());
                        runnableC1785040wRX.q = 5;
                        return;
                    case 9:
                    case 11:
                        Object obj2 = message.obj;
                        runnableC1785040wRX.b = obj2;
                        if (obj2 == null) {
                            return;
                        }
                        runnableC1785040wRX.LIZ();
                        return;
                    case 10:
                        int i2 = message.arg1;
                        int i3 = message.arg2;
                        runnableC1785040wRX.n = i2;
                        runnableC1785040wRX.f3753m = i3;
                        C1784520wQh c1784520wQh3 = runnableC1785040wRX.i;
                        if (c1784520wQh3 != null) {
                            c1784520wQh3.LIZJ();
                            runnableC1785040wRX.i.LIZLLL(runnableC1785040wRX.n, runnableC1785040wRX.f3753m);
                        }
                        C1784530wQi c1784530wQi = runnableC1785040wRX.h;
                        if (c1784530wQi == null) {
                            return;
                        }
                        c1784530wQi.LIZJ();
                        runnableC1785040wRX.h.LIZLLL(runnableC1785040wRX.n, runnableC1785040wRX.f3753m);
                        return;
                    default:
                        super.handleMessage(message);
                        return;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MusMediaRender_run_mHandle");
        this.f = (HandlerC1785030wRW) transmitHandler;
        synchronized (this.p) {
            this.o = true;
            this.p.notify();
        }
        Looper.loop();
        synchronized (this.p) {
            this.o = false;
            this.p.notify();
        }
    }

    public final C1785050wRY LIZIZ() {
        Message messageObtainMessage = obtainMessage(3);
        Message message = new Message();
        message.arg1 = 1;
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.arg2 = 0;
        messageObtainMessage.obj = message;
        sendMessage(messageObtainMessage);
        try {
            synchronized (message) {
                while (message.arg1 != 0) {
                    message.wait(10L);
                }
            }
            InterfaceC1785170wRk interfaceC1785170wRk = (InterfaceC1785170wRk) message.obj;
            if (interfaceC1785170wRk == null) {
                return null;
            }
            C1785050wRY c1785050wRY = new C1785050wRY(interfaceC1785170wRk);
            interfaceC1785170wRk.decRef();
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(c1785050wRY, this);
            return c1785050wRY;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.egl.mus6", "gtex", "java/lang/InterruptedException", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJI() {
        C1785060wRZ c1785060wRZ = this.j;
        if (c1785060wRZ != null) {
            c1785060wRZ.LIZJ();
        }
        C1785060wRZ c1785060wRZ2 = this.k;
        if (c1785060wRZ2 != null) {
            c1785060wRZ2.LIZJ();
        }
        C1784530wQi c1784530wQi = this.h;
        if (c1784530wQi != null) {
            c1784530wQi.LIZJ();
            this.h = null;
        }
        C1784520wQh c1784520wQh = this.i;
        if (c1784520wQh != null) {
            c1784520wQh.LIZJ();
            this.i = null;
        }
        C1785150wRi c1785150wRi = this.d;
        if (c1785150wRi != null) {
            C1785100wRd c1785100wRd = c1785150wRi.LIZ;
            c1785100wRd.LIZ.LIZJ(c1785150wRi.LIZIZ);
            c1785150wRi.LIZIZ = null;
            c1785150wRi.LIZJ = -1;
            c1785150wRi.LIZLLL = -1;
            this.d = null;
        }
        C1785100wRd c1785100wRd2 = this.c;
        if (c1785100wRd2 != null) {
            c1785100wRd2.LIZ.release();
            this.c = null;
        }
    }

    public final void LIZ() {
        Object objEglGetCurrentContext;
        C1785150wRi c1785150wRi = this.d;
        if (c1785150wRi != null) {
            C1785100wRd c1785100wRd = c1785150wRi.LIZ;
            c1785100wRd.LIZ.LIZJ(c1785150wRi.LIZIZ);
            c1785150wRi.LIZIZ = null;
            c1785150wRi.LIZJ = -1;
            c1785150wRi.LIZLLL = -1;
        }
        Object obj = this.b;
        if (obj != null) {
            if (obj instanceof Surface) {
                this.d = new C1785070wRa(this.c, (Surface) obj);
            } else if (obj instanceof SurfaceTexture) {
                this.d = new C1785070wRa(this.c, (SurfaceTexture) obj);
            } else {
                throw new AndroidRuntimeException("UnsupportedOperation");
            }
        } else {
            final C1785100wRd c1785100wRd2 = this.c;
            this.d = new C1785150wRi(c1785100wRd2) { // from class: X.0wRb
                {
                    super(c1785100wRd2);
                    if (this.LIZIZ == null) {
                        this.LIZIZ = c1785100wRd2.LIZ.LIZ();
                        this.LIZJ = 1;
                        this.LIZLLL = 1;
                        return;
                    }
                    throw new IllegalStateException("surface already created");
                }
            };
        }
        C1785150wRi c1785150wRi2 = this.d;
        int iLJI = c1785150wRi2.LIZJ;
        if (iLJI < 0) {
            C1785100wRd c1785100wRd3 = c1785150wRi2.LIZ;
            iLJI = c1785100wRd3.LIZ.LJI(12375, c1785150wRi2.LIZIZ);
        }
        this.n = iLJI;
        C1785150wRi c1785150wRi3 = this.d;
        int iLJI2 = c1785150wRi3.LIZLLL;
        if (iLJI2 < 0) {
            C1785100wRd c1785100wRd4 = c1785150wRi3.LIZ;
            iLJI2 = c1785100wRd4.LIZ.LJI(12374, c1785150wRi3.LIZIZ);
        }
        this.f3753m = iLJI2;
        C1785150wRi c1785150wRi4 = this.d;
        C1785100wRd c1785100wRd5 = c1785150wRi4.LIZ;
        c1785100wRd5.LIZ.LIZLLL(c1785150wRi4.LIZIZ);
        if (C1784140wQ5.LIZ) {
            objEglGetCurrentContext = EGL14.eglGetCurrentContext();
        } else {
            objEglGetCurrentContext = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        }
        this.a = objEglGetCurrentContext;
    }

    public final void LIZJ(Object obj) {
        LJI();
        this.c = new C1785100wRd(obj);
        LIZ();
        this.j = new C1785060wRZ(this.n, this.f3753m);
        this.k = new C1785060wRZ(0, 0);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.g) {
            ((ArrayList) this.g).add((C1785050wRY) surfaceTexture);
        }
        if (this.q == 4) {
            Message messageObtainMessage = obtainMessage(2);
            messageObtainMessage.obj = null;
            sendMessage(messageObtainMessage);
        }
    }

    public RunnableC1785040wRX(Object obj) {
        Object obj2 = new Object();
        this.p = obj2;
        Float fValueOf = Float.valueOf(1.0f);
        this.s = new Pair<>(fValueOf, fValueOf);
        this.g = new ArrayList();
        new ArrayList();
        TransmitThread transmitThread = new TransmitThread(this);
        this.e = transmitThread;
        this.a = null;
        this.b = obj;
        this.o = false;
        this.q = 3;
        ThreadMethodProxy.start(transmitThread);
        synchronized (obj2) {
            while (!this.o) {
                try {
                    this.p.wait(10L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.egl.mus6", "wathru", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
        this.r = new float[16];
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0wQe, X.0wQi] */
    public final void LJ(C1785050wRY c1785050wRY) {
        if (this.q != 4) {
            return;
        }
        if (this.h == null) {
            ?? r2 = new C1784520wQh() { // from class: X.0wQi
                @Override // X.C1784500wQf
                public final String[] LIZ() {
                    return new String[]{"attribute vec2 a_pos;\nattribute vec2 a_tex;\nvarying vec2 v_tex;\nuniform mat4 u_mvp;\nuniform mat4 u_tex_trans;\nvoid main() {\n   gl_Position = u_mvp * vec4(a_pos, 0.0, 1.0);\n   v_tex = (u_tex_trans * vec4(a_tex, 0.0, 1.0)).st;\n}\n", "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES u_tex;\nvarying vec2 v_tex;\nvoid main() {\n  gl_FragColor = texture2D(u_tex, v_tex);\n}\n"};
                }
            };
            this.h = r2;
            if (!r2.LIZLLL(this.n, this.f3753m) && this.q != 3) {
                LJI();
                this.q = 3;
            }
            this.l = new float[16];
        }
        if (this.h == null || c1785050wRY == null || this.b == null) {
            return;
        }
        synchronized (c1785050wRY) {
            if (c1785050wRY.LIZJ) {
                return;
            }
            c1785050wRY.updateTexImage();
            long timestamp = c1785050wRY.getTimestamp();
            if (!c1785050wRY.LIZIZ) {
                return;
            }
            InterfaceC1785170wRk interfaceC1785170wRk = c1785050wRY.LIZ;
            c1785050wRY.getTransformMatrix(this.l);
            Matrix.setIdentityM(this.r, 0);
            Matrix.scaleM(this.r, 0, ((Float) this.s.first).floatValue(), ((Float) this.s.second).floatValue(), 1.0f);
            GLES20.glViewport(0, 0, this.n, this.f3753m);
            C1784530wQi c1784530wQi = this.h;
            int iLock = interfaceC1785170wRk.lock();
            float[] fArr = this.l;
            float[] fArr2 = this.r;
            if (c1784530wQi.LJIIIZ) {
                GLES20.glClear(16640);
                GLES20.glUseProgram(c1784530wQi.LIZJ);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(36197, iLock);
                c1784530wQi.LIZIZ();
                GLES20.glUniformMatrix4fv(c1784530wQi.LJFF, 1, false, fArr2, 0);
                if (fArr == null) {
                    fArr = C1784140wQ5.LIZIZ;
                }
                GLES20.glUniformMatrix4fv(c1784530wQi.LJI, 1, false, fArr, 0);
                GLES20.glUniform1i(c1784530wQi.LJII, 0);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glDisableVertexAttribArray(0);
                GLES20.glDisableVertexAttribArray(1);
                GLES20.glBindBuffer(34962, 0);
                GLES20.glBindTexture(36197, 0);
            }
            interfaceC1785170wRk.unlock();
            C1785150wRi c1785150wRi = this.d;
            C1785100wRd c1785100wRd = c1785150wRi.LIZ;
            c1785100wRd.LIZ.LIZIZ(timestamp, c1785150wRi.LIZIZ);
            C1785150wRi c1785150wRi2 = this.d;
            C1785100wRd c1785100wRd2 = c1785150wRi2.LIZ;
            c1785100wRd2.LIZ.LJ(c1785150wRi2.LIZIZ);
        }
    }

    public final void LIZLLL(Message message, int i, int i2) {
        InterfaceC1785170wRk interfaceC1785170wRkLIZIZ;
        C1785060wRZ c1785060wRZ;
        if (i == 0 && i2 == 0 && (c1785060wRZ = this.k) != null) {
            interfaceC1785170wRkLIZIZ = c1785060wRZ.LIZIZ();
        } else {
            C1785060wRZ c1785060wRZ2 = this.j;
            if (c1785060wRZ2 != null) {
                interfaceC1785170wRkLIZIZ = c1785060wRZ2.LIZIZ();
            } else {
                interfaceC1785170wRkLIZIZ = null;
            }
        }
        message.obj = interfaceC1785170wRkLIZIZ;
        synchronized (message) {
            message.arg1 = 0;
            message.notify();
        }
    }
}
