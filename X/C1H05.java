package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* renamed from: X.1H05, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H05 extends TextureView implements TextureView.SurfaceTextureListener, View.OnLayoutChangeListener {
    public static final C1H07 l = new C1H07();
    public InterfaceC21406918jI a;
    public final WeakReference<C1H05> b;
    public C1H06 c;
    public C1H03 d;
    public boolean e;
    public C1H02 f;
    public C1H0F g;
    public C1H0G h;
    public int i;
    public int j;
    public boolean k;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setGLWrapper(C1H0H c1h0h) {
    }

    public int getDebugFlags() {
        return this.i;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.k;
    }

    public final void LJFF() {
        if (this.c == null) {
        } else {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public final void finalize() throws Throwable {
        try {
            C1H06 c1h06 = this.c;
            if (c1h06 != null) {
                c1h06.requestExitAndWait();
            }
        } finally {
            super.finalize();
        }
    }

    public int getRenderMode() {
        int i;
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        synchronized (l) {
            i = c1h06.G;
        }
        return i;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        C1H06 c1h06 = this.c;
        if (c1h06 != null) {
            c1h06.requestExitAndWait();
        }
        this.e = true;
        super.onDetachedFromWindow();
    }

    public final void requestRender() {
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        C1H07 c1h07 = l;
        synchronized (c1h07) {
            c1h06.H = true;
            c1h07.notifyAll();
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        if (this.e && this.d != null) {
            C1H06 c1h06 = this.c;
            if (c1h06 != null) {
                synchronized (l) {
                    i = c1h06.G;
                }
            } else {
                i = 1;
            }
            C1H06 c1h062 = new C1H06(this.b);
            this.c = c1h062;
            if (i != 1) {
                c1h062.setRenderMode(i);
            }
            ThreadMethodProxy.start(this.c);
        }
        this.e = false;
    }

    public final void onPause() {
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        C1H07 c1h07 = l;
        synchronized (c1h07) {
            c1h06.w = true;
            c1h07.notifyAll();
            while (!c1h06.v && !c1h06.x) {
                try {
                    l.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.glt1", "opau", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
            }
        }
    }

    public void setDebugFlags(int i) {
        this.i = i;
    }

    public void setMonitor(InterfaceC21406918jI interfaceC21406918jI) {
        this.a = interfaceC21406918jI;
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.k = z;
    }

    public void setEGLConfigChooser(C1H02 c1h02) {
        LJFF();
        this.f = c1h02;
    }

    public void setEGLContextClientVersion(int i) {
        LJFF();
        this.j = i;
    }

    public void setEGLContextFactory(C1H0F c1h0f) {
        LJFF();
        this.g = c1h0f;
    }

    public void setEGLWindowSurfaceFactory(C1H0G c1h0g) {
        LJFF();
        this.h = c1h0g;
    }

    public C1H05(Context context) {
        super(context, null);
        this.b = new WeakReference<>(this);
        setSurfaceTextureListener(this);
    }

    public void setEGLConfigChooser(boolean z) {
        setEGLConfigChooser(new C1H04(this, z));
    }

    public final void LJI(Runnable runnable) {
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        C1H07 c1h07 = l;
        synchronized (c1h07) {
            c1h06.f4953J.add(runnable);
            c1h07.notifyAll();
        }
    }

    public void setRenderMode(int i) {
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        if (i >= 0 && i <= 1) {
            C1H07 c1h07 = l;
            synchronized (c1h07) {
                c1h06.G = i;
                c1h07.notifyAll();
            }
            return;
        }
        throw new IllegalArgumentException("renderMode");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        C1H07 c1h07 = l;
        synchronized (c1h07) {
            c1h06.y = false;
            c1h07.notifyAll();
            while (!c1h06.A && !c1h06.v) {
                try {
                    l.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.glt1", "surdes5", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.GLTextureView", "com_ss_android_ugc_aweme_live_alphaplayer_GLTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setRenderer(C1H03 c1h03) {
        LJFF();
        if (this.f == null) {
            this.f = new C1H04(this, true);
        }
        if (this.g == null) {
            this.g = new C1H08(this);
        }
        if (this.h == null) {
            this.h = new C1H0G() { // from class: X.1H09
            };
        }
        this.d = c1h03;
        C1H06 c1h06 = new C1H06(this.b);
        this.c = c1h06;
        ThreadMethodProxy.start(c1h06);
    }

    public final void LJII(int i, int i2) {
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        C1H07 c1h07 = l;
        synchronized (c1h07) {
            c1h06.E = i;
            c1h06.F = i2;
            c1h06.K = true;
            c1h06.H = true;
            c1h06.I = false;
            c1h07.notifyAll();
            while (!c1h06.v && !c1h06.x && !c1h06.I && c1h06.B && c1h06.C && c1h06.readyToDraw()) {
                try {
                    l.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.glt1", "owires9", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        LJII(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C1H06 c1h06 = this.c;
        c1h06.getClass();
        C1H07 c1h07 = l;
        synchronized (c1h07) {
            c1h06.y = true;
            c1h07.notifyAll();
            while (c1h06.A && !c1h06.v) {
                try {
                    l.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.glt1", "surcr", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
            }
        }
        LJII(i, i2);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        getSurfaceTexture();
        LJII(i3 - i, i4 - i2);
    }
}
