package X;

import Y.AObjectS338S0100000_51;
import android.content.Context;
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
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.util.List;

/* renamed from: X.1Gzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354801Gzr extends C1H05 implements InterfaceC2354591GzW {

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f4951m;
    public float n;
    public float o;
    public DataSource.ScaleType p;
    public C1H00 q;
    public InterfaceC21407218jL r;
    public Surface s;

    /* renamed from: t, reason: collision with root package name */
    public C2352201Gvf f4952t;
    public boolean u;
    public InterfaceC21409018jd v;
    public boolean w;
    public final C2354821Gzt x;

    @Override // X.InterfaceC2354591GzW
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC2354591GzW
    public /* bridge */ /* synthetic */ void setConfiguration(C2339031GaQ c2339031GaQ) {
    }

    @Override // X.InterfaceC2354591GzW
    public final boolean LIZ() {
        return this.f4951m;
    }

    @Override // X.InterfaceC2354591GzW
    public boolean getLastFrameHold() {
        return this.u;
    }

    @Override // X.InterfaceC2354591GzW
    public DataSource.ScaleType getScaleType() {
        return this.p;
    }

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    @Override // X.C1H05, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LJI(new Runnable() { // from class: X.14YM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("alpha-play-");
                sb.append(threadCurrentThread.getName());
                ThreadMethodProxy.setName(threadCurrentThread, StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.InterfaceC2354591GzW
    public final void onCompletion() {
        C2354731Gzk c2354731Gzk = (C2354731Gzk) this.q;
        c2354731Gzk.n.compareAndSet(true, false);
        c2354731Gzk.q.requestRender();
        c2354731Gzk.LJI();
        c2354731Gzk.B = null;
    }

    @Override // X.InterfaceC2354591GzW
    public final void onFirstFrame() {
        C2354731Gzk c2354731Gzk = (C2354731Gzk) this.q;
        c2354731Gzk.o.set(0);
        c2354731Gzk.n.compareAndSet(false, true);
        c2354731Gzk.q.requestRender();
        c2354731Gzk.F = true;
    }

    @Override // X.InterfaceC2354591GzW
    public final void release() {
        C2354821Gzt c2354821Gzt = this.x;
        if (c2354821Gzt != null) {
            Surface surface = c2354821Gzt.LIZ.s;
            if (surface != null) {
                surface.release();
            }
            c2354821Gzt.LIZ.f4951m = false;
            c2354821Gzt.LIZ.s = null;
        }
        C1H00 c1h00 = this.q;
        if (c1h00 != null) {
            ((C2354731Gzk) c1h00).LJFF();
        }
    }

    @Override // X.InterfaceC2354591GzW
    public void setEnableElementEvent(boolean z) {
        this.w = z;
    }

    @Override // X.InterfaceC2354591GzW
    public void setLastFrameHold(boolean z) {
        this.u = z;
    }

    @Override // X.InterfaceC2354591GzW
    public void setOnElementClickListener(InterfaceC21409018jd interfaceC21409018jd) {
        this.v = interfaceC21409018jd;
    }

    @Override // X.InterfaceC2354591GzW
    public void setPlayerController(InterfaceC21407218jL interfaceC21407218jL) {
        this.r = interfaceC21407218jL;
    }

    @Override // X.InterfaceC2354591GzW
    public void setFirstGLFrameListener(InterfaceC21398518hw interfaceC21398518hw) {
        ((C2354731Gzk) this.q).E = interfaceC21398518hw;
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
        LJI(new Runnable() { // from class: X.1Gzz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1H00 c1h00 = this.b.q;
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
        this.p = dataInfo.getScaleType();
        if (this.q == null) {
            return;
        }
        LJI(new Runnable() { // from class: X.1Gzx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((C2354731Gzk) this.b.q).LJII(dataInfo);
            }
        });
    }

    public C2354801Gzr(Context context) {
        super(context);
        C2354821Gzt c2354821Gzt = new C2354821Gzt(this);
        this.x = c2354821Gzt;
        if (!isInEditMode()) {
            setEGLContextClientVersion(2);
            setEGLConfigChooser(new C1H0E(this, 8, 16));
            C1H00 c1h00 = this.q;
            if (c1h00 != null) {
                ((C2354731Gzk) c1h00).p = c2354821Gzt;
            }
            setPreserveEGLContextOnPause(true);
            setOpaque(false);
        }
    }

    @Override // X.InterfaceC2354591GzW
    public void setVideoRenderer(C1H00 c1h00) {
        this.q = c1h00;
        this.f4952t = new C2352201Gvf(c1h00, new AObjectS338S0100000_51(this, 10));
        setRenderer(c1h00);
        C1H00 c1h002 = this.q;
        if (c1h002 != null) {
            ((C2354731Gzk) c1h002).p = this.x;
        }
        setRenderMode(0);
    }

    @Override // X.C1H05, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C2352201Gvf c2352201Gvf;
        if (this.w && this.v != null && (c2352201Gvf = this.f4952t) != null && c2352201Gvf.LIZ(this, motionEvent)) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.AlphaVideoTextureView", "com_ss_android_ugc_aweme_live_alphaplayer_AlphaVideoTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LIZLLL(this.n, this.o);
    }

    @Override // X.InterfaceC2354591GzW
    public final void LIZLLL(float f, float f2) {
        if (f > 0.0f && f2 > 0.0f) {
            this.n = f;
            this.o = f2;
        }
        if (this.q == null) {
            return;
        }
        final float measuredWidth = getMeasuredWidth();
        final float measuredHeight = getMeasuredHeight();
        LJI(new Runnable() { // from class: X.1Gzv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2354801Gzr c2354801Gzr = this.c;
                ((C2354731Gzk) c2354801Gzr.q).LJ(measuredWidth, measuredHeight, c2354801Gzr.n, c2354801Gzr.o);
            }
        });
    }
}
