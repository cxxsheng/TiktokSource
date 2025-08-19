package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0ZR7, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZR7 extends TextureRenderView {
    public SurfaceTexture q;
    public Surface r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public TextureView.SurfaceTextureListener f2665t;

    public C0ZR7() {
        throw null;
    }

    public Surface getSurface() {
        return this.r;
    }

    @Override // com.bytedance.android.livesdkapi.view.TextureRenderView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void LJIIIIZZ() {
        SurfaceTexture surfaceTexture = this.q;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.q = null;
        }
        Surface surface = this.r;
        if (surface != null) {
            surface.release();
            this.r = null;
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.f2665t = surfaceTextureListener;
    }

    public C0ZR7(Context context) {
        super(context, 0);
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZR8
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.f2665t;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                C0ZR7 c0zr7 = this.a;
                c0zr7.s = false;
                TextureView.SurfaceTextureListener surfaceTextureListener = c0zr7.f2665t;
                if ((surfaceTextureListener == null || !surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) && this.a.f2665t != null) {
                    return false;
                }
                this.a.getClass();
                this.a.LJIIIIZZ();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.f2665t;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                this.a.LJIIIIZZ();
                C0ZR7 c0zr7 = this.a;
                if (c0zr7.q == null) {
                    c0zr7.q = surfaceTexture;
                    c0zr7.r = new Surface(this.a.q);
                }
                C0ZR7 c0zr72 = this.a;
                c0zr72.s = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = c0zr72.f2665t;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(c0zr72.q, i, i2);
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.view.TextureRenderView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.v.kee7", "com_bytedance_android_livesdkapi_view_KeepSurfaceTextureRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        Surface surface;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            if (this.q != null && (surface = this.r) != null && surface.isValid()) {
                if (!this.s) {
                    if (this.q != getSurfaceTexture()) {
                        try {
                            setSurfaceTexture(this.q);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv4.v.kee7", "res3", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        this.s = true;
                        TextureView.SurfaceTextureListener surfaceTextureListener = this.f2665t;
                        if (surfaceTextureListener != null) {
                            surfaceTextureListener.onSurfaceTextureAvailable(this.q, getWidth(), getHeight());
                            return;
                        }
                        return;
                    }
                    LJIIIIZZ();
                    return;
                }
                return;
            }
            LJIIIIZZ();
        }
    }
}
