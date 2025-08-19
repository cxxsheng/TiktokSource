package X;

import Y.AObjectS338S0100000_51;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Process;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.1Gzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354791Gzq extends GLSurfaceView implements InterfaceC2354591GzW {
    public static volatile C1H01 n;
    public AsyncContext _async_context;
    public volatile boolean a;
    public float b;
    public float c;
    public DataSource.ScaleType d;
    public C1H00 e;
    public InterfaceC21407218jL f;
    public Surface g;
    public C2352201Gvf h;
    public boolean i;
    public boolean j;
    public InterfaceC21409018jd k;
    public C2339031GaQ l;

    /* renamed from: m, reason: collision with root package name */
    public final C2354811Gzs f4950m;

    @Override // X.InterfaceC2354591GzW
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2354591GzW
    public final boolean LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC2354591GzW
    public boolean getLastFrameHold() {
        return this.i;
    }

    @Override // X.InterfaceC2354591GzW
    public DataSource.ScaleType getScaleType() {
        return this.d;
    }

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: X.1BeS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("alpha-play-");
                sb.append(threadCurrentThread.getName());
                ThreadMethodProxy.setName(threadCurrentThread, StringBuilderCache.release(sb));
                C2339031GaQ c2339031GaQ = this.a.l;
                if (c2339031GaQ != null) {
                    Process.setThreadPriority(c2339031GaQ.LJFF);
                }
            }
        });
    }

    @Override // X.InterfaceC2354591GzW
    public final void onCompletion() {
        C2354731Gzk c2354731Gzk = (C2354731Gzk) this.e;
        c2354731Gzk.n.compareAndSet(true, false);
        c2354731Gzk.q.requestRender();
        c2354731Gzk.LJI();
        c2354731Gzk.B = null;
    }

    @Override // X.InterfaceC2354591GzW
    public final void onFirstFrame() {
        C2354731Gzk c2354731Gzk = (C2354731Gzk) this.e;
        c2354731Gzk.o.set(0);
        c2354731Gzk.n.compareAndSet(false, true);
        c2354731Gzk.q.requestRender();
        c2354731Gzk.F = true;
    }

    @Override // X.InterfaceC2354591GzW
    public final void release() {
        C2354811Gzs c2354811Gzs = this.f4950m;
        if (c2354811Gzs != null) {
            Surface surface = c2354811Gzs.LIZ.g;
            if (surface != null) {
                surface.release();
            }
            c2354811Gzs.LIZ.a = false;
            c2354811Gzs.LIZ.g = null;
        }
        C1H00 c1h00 = this.e;
        if (c1h00 != null) {
            ((C2354731Gzk) c1h00).LJFF();
        }
    }

    public static void setNewInstanceCallback(C1H01 c1h01) {
        n = c1h01;
    }

    @Override // X.InterfaceC2354591GzW
    public void setConfiguration(C2339031GaQ c2339031GaQ) {
        this.l = c2339031GaQ;
    }

    @Override // X.InterfaceC2354591GzW
    public void setEnableElementEvent(boolean z) {
        this.j = z;
    }

    @Override // X.InterfaceC2354591GzW
    public void setLastFrameHold(boolean z) {
        this.i = z;
    }

    @Override // X.InterfaceC2354591GzW
    public void setOnElementClickListener(InterfaceC21409018jd interfaceC21409018jd) {
        this.k = interfaceC21409018jd;
    }

    @Override // X.InterfaceC2354591GzW
    public void setPlayerController(InterfaceC21407218jL interfaceC21407218jL) {
        this.f = interfaceC21407218jL;
    }

    @Override // X.InterfaceC2354591GzW
    public void setFirstGLFrameListener(InterfaceC21398518hw interfaceC21398518hw) {
        ((C2354731Gzk) this.e).E = interfaceC21398518hw;
    }

    @Override // X.InterfaceC2354591GzW
    public final boolean LIZIZ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        return true;
    }

    @Override // X.InterfaceC2354591GzW
    public final void LIZJ(final List<MaskSrc> list) {
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: X.1Gzy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1H00 c1h00 = this.b.e;
                if (c1h00 != null) {
                    ((C2354731Gzk) c1h00).LIZ(list);
                }
            }
        });
    }

    @Override // X.InterfaceC2354591GzW
    public final boolean LJ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return false;
        }
        ViewGroup viewGroup2 = (ViewGroup) getParent();
        if (viewGroup2 == viewGroup) {
            return true;
        }
        LIZIZ(viewGroup2);
        if (viewGroup.indexOfChild(this) != -1) {
            return false;
        }
        viewGroup.addView(this);
        return true;
    }

    @Override // X.InterfaceC2354591GzW
    public void setConfigParams(final DataSource.DataInfo dataInfo) {
        this.d = dataInfo.getScaleType();
        if (this.e == null) {
            return;
        }
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: X.1Gzw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C2354731Gzk) this.b.e).LJII(dataInfo);
            }
        });
    }

    @Override // X.InterfaceC2354591GzW
    public void setVideoRenderer(C1H00 c1h00) {
        this.e = c1h00;
        this.h = new C2352201Gvf(c1h00, new AObjectS338S0100000_51(this, 9));
        setRenderer(c1h00);
        C1H00 c1h002 = this.e;
        if (c1h002 != null) {
            ((C2354731Gzk) c1h002).p = this.f4950m;
        }
        setRenderMode(0);
    }

    public C2354791Gzq(Context context) {
        super(context, null);
        C2354811Gzs c2354811Gzs = new C2354811Gzs(this);
        this.f4950m = c2354811Gzs;
        C1H01 c1h01 = n;
        if (c1h01 != null) {
            ((C1H0K) c1h01).LIZ(this);
        }
        if (!isInEditMode()) {
            setEGLContextClientVersion(2);
            setEGLConfigChooser(8, 8, 8, 8, 16, 0);
            getHolder().setFormat(-3);
            C1H00 c1h00 = this.e;
            if (c1h00 != null) {
                ((C2354731Gzk) c1h00).p = c2354811Gzs;
            }
            setZOrderOnTop(true);
            setPreserveEGLContextOnPause(true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C2352201Gvf c2352201Gvf;
        if (this.j && this.k != null && (c2352201Gvf = this.h) != null && c2352201Gvf.LIZ(this, motionEvent)) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.AlphaVideoSurfaceView", "com_ss_android_ugc_aweme_live_alphaplayer_AlphaVideoSurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LIZLLL(this.b, this.c);
    }

    @Override // X.InterfaceC2354591GzW
    public final void LIZLLL(float f, float f2) {
        if (f > 0.0f && f2 > 0.0f) {
            this.b = f;
            this.c = f2;
        }
        if (this.e == null) {
            return;
        }
        final float measuredWidth = getMeasuredWidth();
        final float measuredHeight = getMeasuredHeight();
        TimonTransmit.android_opengl_GLSurfaceView_queueEvent(this, new Runnable() { // from class: X.1Gzu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2354791Gzq c2354791Gzq = this.c;
                ((C2354731Gzk) c2354791Gzq.e).LJ(measuredWidth, measuredHeight, c2354791Gzq.b, c2354791Gzq.c);
            }
        });
    }
}
