package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0ZRH, reason: invalid class name */
/* loaded from: classes16.dex */
public class C0ZRH extends FrameLayout implements InterfaceC21377718ea, TextureView.SurfaceTextureListener {
    public C0ZRF a;
    public C0ZRI b;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC21377718ea
    public Context getViewContext() {
        return getContext();
    }

    @Override // X.InterfaceC21377718ea
    public final void releaseSurface() {
        C0ZRF c0zrf = this.a;
        if (c0zrf != null) {
            c0zrf.LIZ();
        }
    }

    @Override // X.InterfaceC21377718ea
    public Surface getSurface() {
        C0ZRF c0zrf = this.a;
        if (c0zrf != null) {
            return c0zrf.getSurface();
        }
        return null;
    }

    public void setVideoViewCallback(C0ZRI c0zri) {
        this.b = c0zri;
    }

    public void setSurfaceLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
        }
    }

    @Override // X.InterfaceC21377718ea
    public void setSurfaceViewVisibility(int i) {
        C0ZRF c0zrf = this.a;
        if (c0zrf != null) {
            c0zrf.setVisibility(i);
        }
    }

    public void setTextureViewOnTouchListener(View.OnTouchListener onTouchListener) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, onTouchListener);
    }

    public C0ZRH(Context context) {
        super(context);
        C0ZRF c0zrf = new C0ZRF(context);
        this.a = c0zrf;
        c0zrf.setSurfaceTextureListener(this);
        addView(this.a, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        boolean z = false;
        this.a.setKeepScreenOn(false);
        C0ZRI c0zri = this.b;
        if (c0zri != null) {
            c0zri.onSurfaceTextureDestroyed(surfaceTexture);
        }
        C0ZRF c0zrf = this.a;
        if (c0zrf.b && c0zrf.d) {
            z = true;
        }
        return !z;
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.vi.BDASplashVideoView", "com_ss_android_ad_splash_core_video_BDASplashVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.a.setKeepScreenOn(true);
        C0ZRI c0zri = this.b;
        if (c0zri != null) {
            c0zri.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        }
    }
}
