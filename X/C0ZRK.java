package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0ZRK, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZRK extends TextureView {
    public TextureView.SurfaceTextureListener a;
    public boolean b;
    public boolean c;
    public Surface d;
    public SurfaceTexture e;

    public Surface getSurface() {
        return this.d;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public void setCachedSurface(Surface surface) {
        this.d = surface;
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.a = surfaceTextureListener;
    }

    public C0ZRK(Context context) {
        super(context, null);
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZRL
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
                C0ZRK c0zrk = this.a;
                if (!c0zrk.b && (surface = c0zrk.d) != null) {
                    surface.release();
                    C0ZRK c0zrk2 = this.a;
                    c0zrk2.d = null;
                    c0zrk2.e = null;
                }
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.a;
                if (surfaceTextureListener != null && surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture)) {
                    this.a.LIZ(false);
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
                C0ZRK c0zrk = this.a;
                c0zrk.c = true;
                Surface surface = c0zrk.d;
                if (surface != null && (!c0zrk.b || !surface.isValid())) {
                    this.a.d.release();
                    C0ZRK c0zrk2 = this.a;
                    c0zrk2.d = null;
                    c0zrk2.e = null;
                }
                C0ZRK c0zrk3 = this.a;
                if (c0zrk3.d == null) {
                    c0zrk3.d = new Surface(surfaceTexture);
                    this.a.e = surfaceTexture;
                } else {
                    try {
                        SurfaceTexture surfaceTexture2 = c0zrk3.e;
                        if (surfaceTexture2 != null) {
                            c0zrk3.setSurfaceTexture(surfaceTexture2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.vi.VideoTextureView$1", "onSurfaceTextureAvailable", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                C0ZRK c0zrk4 = this.a;
                c0zrk4.b = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = c0zrk4.a;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(c0zrk4.e, i, i2);
                }
            }
        });
    }

    public final void LIZ(boolean z) {
        if (z) {
            SurfaceTexture surfaceTexture = this.e;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.e = null;
            }
            Surface surface = this.d;
            if (surface != null) {
                surface.release();
            }
        }
        this.b = false;
        this.c = false;
        this.d = null;
        this.e = null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.exc.vi.VideoTextureView", "com_ss_android_excitingvideo_video_VideoTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
