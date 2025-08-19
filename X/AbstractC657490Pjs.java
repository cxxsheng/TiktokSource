package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.opengl.GLES11;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.nio.IntBuffer;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import t.TimonTransmit;

/* renamed from: X.0Pjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC657490Pjs extends GLSurfaceView implements GLSurfaceView.Renderer, InterfaceC657530Pjw {
    public AsyncContext _async_context;
    public GL10 gl;
    public long glThreadId;
    public boolean isFirstFrame;
    public C1H1H mCanvas;
    public InterfaceC657520Pjv onSizeChangeCallback;

    public boolean com_bytedance_android_live_ktv_common_canvasgl_glview_GLView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract void onGLDraw(InterfaceC656450PiC interfaceC656450PiC);

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_ktv_common_canvasgl_glview_GLView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setOnSizeChangeCallback(InterfaceC657520Pjv interfaceC657520Pjv) {
    }

    public abstract boolean useGLChoreographer();

    @Override // android.opengl.GLSurfaceView, X.InterfaceC657530Pjw
    public void requestRender() {
        super.requestRender();
    }

    public void restart() {
        onResume();
    }

    public void clearBitmapCache() {
        C1H1H c1h1h = this.mCanvas;
        if (c1h1h != null) {
            c1h1h.LIZ();
        }
    }

    public void stop() {
        C1H1Q c1h1q;
        onPause();
        C1H1H c1h1h = this.mCanvas;
        if (c1h1h != null && (c1h1q = c1h1h.LJI) != null) {
            c1h1q.destroy();
        }
    }

    public void init() {
        setZOrderOnTop(true);
        setEGLContextClientVersion(2);
        setEGLConfigChooser(8, 8, 8, 8, 16, 0);
        setPreserveEGLContextOnPause(true);
        getHolder().setFormat(-3);
        setRenderer(this);
        setRenderMode(0);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (useGLChoreographer()) {
            long j = this.glThreadId;
            ConcurrentHashMap<Long, C657580Pk1> concurrentHashMap = C657580Pk1.LJIIJJI;
            C657580Pk1 c657580Pk1 = concurrentHashMap.get(Long.valueOf(j));
            if (c657580Pk1 != null || (c657580Pk1 = C657580Pk1.LJIIL.get(Long.valueOf(j))) != null) {
                QmiHandler.removeCallbacksAndMessages2(c657580Pk1.LJ, null);
                c657580Pk1.LJFF.quit();
                concurrentHashMap.remove(Long.valueOf(c657580Pk1.LIZIZ));
                C657580Pk1.LJIIL.remove(Long.valueOf(c657580Pk1.LIZJ));
            }
            this.isFirstFrame = true;
        }
    }

    public AbstractC657490Pjs(Context context) {
        super(context);
        this.isFirstFrame = true;
        init();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        if (useGLChoreographer()) {
            C657580Pk1 c657580Pk1LIZJ = C657580Pk1.LIZJ();
            if (this.isFirstFrame && c657580Pk1LIZJ != null) {
                requestRender();
                final HandlerC657590Pk2 handlerC657590Pk2 = c657580Pk1LIZJ.LJ;
                final long j = c657580Pk1LIZJ.LIZ;
                handlerC657590Pk2.postDelayed(new Runnable(handlerC657590Pk2, this, j) { // from class: X.0Pjt
                    public CallbackRunnable _d_p;
                    public final InterfaceC657530Pjw a;
                    public final Handler b;
                    public final long c;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.requestRender();
                        this.b.postDelayed(this, this.c);
                    }

                    {
                        this.a = this;
                        this.b = handlerC657590Pk2;
                        this.c = j;
                    }
                }, j);
                this.isFirstFrame = false;
            }
        }
        this.gl = gl10;
        this.mCanvas.LIZIZ.getClass();
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        onGLDraw(this.mCanvas);
    }

    public AbstractC657490Pjs(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isFirstFrame = true;
        init();
    }

    public void getDrawingBitmap(final Rect rect, InterfaceC657510Pju interfaceC657510Pju) {
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: X.0Pjq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                AbstractC657490Pjs abstractC657490Pjs = this.b;
                GL10 gl10 = abstractC657490Pjs.gl;
                if (gl10 == null) {
                    return;
                }
                abstractC657490Pjs.onDrawFrame(gl10);
                AbstractC657490Pjs abstractC657490Pjs2 = this.b;
                abstractC657490Pjs2.onDrawFrame(abstractC657490Pjs2.gl);
                Rect rect2 = rect;
                int i = rect2.left;
                int i2 = rect2.top;
                int i3 = rect2.right;
                int i4 = rect2.bottom;
                int height = this.b.getHeight();
                int i5 = i3 * i4;
                int[] iArr = new int[i5];
                int[] iArr2 = new int[i5];
                IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
                intBufferWrap.position(0);
                try {
                    GLES11.glReadPixels(i, (height - i4) - i2, i3, i4, 6408, 5121, intBufferWrap);
                    for (int i6 = 0; i6 < i4; i6++) {
                        int i7 = i6 * i3;
                        int i8 = ((i4 - i6) - 1) * i3;
                        for (int i9 = 0; i9 < i3; i9++) {
                            int i10 = iArr[i7 + i9];
                            iArr2[i8 + i9] = (i10 & (-16711936)) | ((i10 << 16) & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) | ((i10 >> 16) & 255);
                        }
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr2, i3, i4, Bitmap.Config.ARGB_8888);
                } catch (GLException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.ope149", "cbitfglsur", "android/opengl/GLException", ProfileManager.VERSION);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                }
                TimonTransmit.android_view_View_post(this.b, new Runnable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap) { // from class: X.0Pjr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        getClass();
                        throw null;
                    }
                });
            }
        });
        requestRender();
    }

    public static boolean com_bytedance_android_live_ktv_common_canvasgl_glview_GLView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AbstractC657490Pjs abstractC657490Pjs, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(abstractC657490Pjs.com_bytedance_android_live_ktv_common_canvasgl_glview_GLView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, abstractC657490Pjs);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.GLView", "com_bytedance_android_live_ktv_common_canvasgl_glview_GLView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.mCanvas = new C1H1H();
        this.glThreadId = ThreadMethodProxy.currentThread().getId();
        if (useGLChoreographer()) {
            long id = ThreadMethodProxy.currentThread().getId();
            ConcurrentHashMap<Long, C657580Pk1> concurrentHashMap = C657580Pk1.LJIIJJI;
            if (!concurrentHashMap.containsKey(Long.valueOf(id))) {
                concurrentHashMap.put(Long.valueOf(id), new C657580Pk1(id));
            }
        }
    }

    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        C1H1H c1h1h = this.mCanvas;
        c1h1h.LIZLLL = i;
        c1h1h.LJ = i2;
        ((C1H1F) c1h1h.LIZIZ).LJIIIZ(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
