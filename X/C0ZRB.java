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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZRB, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZRB extends TextureView {
    public SurfaceTexture a;
    public Surface b;
    public boolean c;
    public TextureView.SurfaceTextureListener d;

    public final Surface getSurface() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void LIZ() {
        SurfaceTexture surfaceTexture = this.a;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.a = null;
        }
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
            this.b = null;
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.d = surfaceTextureListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZRB(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZRC
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture texture) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.d;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureUpdated(texture);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                C0ZRB c0zrb = this.a;
                c0zrb.c = false;
                TextureView.SurfaceTextureListener surfaceTextureListener = c0zrb.d;
                if (surfaceTextureListener != null) {
                    Intrinsics.checkNotNull(surfaceTextureListener);
                    if (!surfaceTextureListener.onSurfaceTextureDestroyed(texture)) {
                        return false;
                    }
                }
                this.a.getClass();
                this.a.LIZ();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture texture, int i, int i2) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                TextureView.SurfaceTextureListener surfaceTextureListener = this.a.d;
                if (surfaceTextureListener != null) {
                    surfaceTextureListener.onSurfaceTextureSizeChanged(texture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture texture, int i, int i2) {
                Intrinsics.checkNotNullParameter(texture, "texture");
                this.a.LIZ();
                C0ZRB c0zrb = this.a;
                if (c0zrb.a == null) {
                    c0zrb.a = texture;
                    c0zrb.b = new Surface(this.a.a);
                }
                C0ZRB c0zrb2 = this.a;
                c0zrb2.c = true;
                TextureView.SurfaceTextureListener surfaceTextureListener = c0zrb2.d;
                if (surfaceTextureListener != null) {
                    SurfaceTexture surfaceTexture = c0zrb2.a;
                    Intrinsics.checkNotNull(surfaceTexture);
                    surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i, i2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.dir11", "com_ss_android_ugc_aweme_minigame_impl_merge_feed_directplay_DirectPlayTextureRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            if (this.a != null && (surface = this.b) != null) {
                Intrinsics.checkNotNull(surface);
                if (surface.isValid()) {
                    if (!this.c) {
                        if (this.a != getSurfaceTexture()) {
                            try {
                                SurfaceTexture surfaceTexture = this.a;
                                Intrinsics.checkNotNull(surfaceTexture);
                                setSurfaceTexture(surfaceTexture);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.dir11", "res3", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            this.c = true;
                            TextureView.SurfaceTextureListener surfaceTextureListener = this.d;
                            if (surfaceTextureListener != null) {
                                Intrinsics.checkNotNull(surfaceTextureListener);
                                SurfaceTexture surfaceTexture2 = this.a;
                                Intrinsics.checkNotNull(surfaceTexture2);
                                surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture2, getWidth(), getHeight());
                                return;
                            }
                            return;
                        }
                        LIZ();
                        return;
                    }
                    return;
                }
            }
            LIZ();
        }
    }
}
