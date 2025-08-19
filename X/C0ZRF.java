package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0ZRF, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZRF extends TextureView {
    public TextureView.SurfaceTextureListener a;
    public final boolean b;
    public boolean c;
    public boolean d;
    public Surface e;
    public SurfaceTexture f;
    public int g;
    public int h;

    public Surface getSurface() {
        return this.e;
    }

    public final void LIZ() {
        this.c = false;
        this.d = false;
        this.e = null;
        this.f = null;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.a = surfaceTextureListener;
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 24 && drawable != null) {
            setBackgroundDrawable(drawable);
        }
    }

    public C0ZRF(Context context) {
        super(context, null);
        this.b = true;
        this.g = -1;
        this.h = -1;
        context.getResources().getDisplayMetrics();
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZRG
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                Surface surface;
                C0ZRF c0zrf = this.a;
                if (c0zrf.b && !c0zrf.c && (surface = c0zrf.e) != null) {
                    surface.release();
                    C0ZRF c0zrf2 = this.a;
                    c0zrf2.e = null;
                    c0zrf2.f = null;
                }
                this.a.getClass();
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null && surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) {
                    this.a.LIZ();
                    return true;
                }
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                C0ZRF c0zrf = this.a;
                if (c0zrf.b) {
                    c0zrf.d = true;
                    Surface surface = c0zrf.e;
                    if (surface != null && (!c0zrf.c || !surface.isValid())) {
                        this.a.e.release();
                        C0ZRF c0zrf2 = this.a;
                        c0zrf2.e = null;
                        c0zrf2.f = null;
                    }
                    C0ZRF c0zrf3 = this.a;
                    if (c0zrf3.e == null) {
                        c0zrf3.e = new Surface(surfaceTexture);
                        this.a.f = surfaceTexture;
                    } else {
                        try {
                            SurfaceTexture surfaceTexture2 = c0zrf3.f;
                            if (surfaceTexture2 != null) {
                                c0zrf3.setSurfaceTexture(surfaceTexture2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.vi.BDASplashVideoTextureView$1", "onSurfaceTextureAvailable", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    this.a.getClass();
                    this.a.c = true;
                } else {
                    c0zrf.e = new Surface(surfaceTexture);
                    this.a.f = surfaceTexture;
                }
                C0ZRF c0zrf4 = this.a;
                TextureView.SurfaceTextureListener surfaceTextureListener = c0zrf4.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(c0zrf4.f, i, i2);
                }
            }
        });
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.vi.BDASplashVideoTextureView", "com_ss_android_ad_splash_core_video_BDASplashVideoTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.g != -1 && this.h != -1) {
            int iMax = Math.max(getSuggestedMinimumWidth(), this.g) + getPaddingLeft() + getPaddingRight();
            int iMax2 = Math.max(getSuggestedMinimumHeight(), this.h) + getPaddingTop() + getPaddingBottom();
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            if (mode == 1073741824) {
                iMax = size;
            } else if (mode == Integer.MIN_VALUE) {
                iMax = Math.min(iMax, size);
            }
            if (mode2 == 1073741824) {
                iMax2 = size2;
            } else if (mode2 == Integer.MIN_VALUE) {
                iMax2 = Math.min(iMax2, size2);
            }
            float f = iMax2 / iMax;
            int i3 = this.h;
            int i4 = this.g;
            if (((i3 * 1.05f) / i4) + 0.01f > f) {
                iMax2 = (i3 * iMax) / i4;
            } else {
                iMax = (i4 * iMax2) / i3;
            }
            setMeasuredDimension(iMax, iMax2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
