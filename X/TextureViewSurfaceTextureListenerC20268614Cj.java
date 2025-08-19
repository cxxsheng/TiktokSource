package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class TextureViewSurfaceTextureListenerC20268614Cj extends TextureView implements TextureView.SurfaceTextureListener {
    public boolean a;
    public ECVideoPlayer b;
    public SurfaceTexture c;
    public Surface d;
    public C20216713wo e;
    public final C20268714Ck f;
    public int g;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    public final int getScaleType() {
        return this.g;
    }

    public final void setScaleType(int i) {
        this.g = i;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextureViewSurfaceTextureListenerC20268614Cj(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new C20268714Ck(this);
        this.g = 1;
        setSurfaceTextureListener(this);
    }

    public final void setDebugView(C20216713wo ecDebugView) {
        Intrinsics.checkNotNullParameter(ecDebugView, "ecDebugView");
        this.e = ecDebugView;
        if (this.a) {
            Surface surface = this.d;
            Intrinsics.checkNotNull(surface);
            ecDebugView.LIZ(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        TextView textView;
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        C20216713wo c20216713wo = this.e;
        if (c20216713wo != null && (textView = c20216713wo.e) != null) {
            textView.setText("surface:none");
        }
        this.a = false;
        ECVideoPlayer eCVideoPlayer = this.b;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIIZ();
        }
        Surface surface = this.d;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture2 = this.c;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        this.c = null;
        this.d = null;
        return false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.ecvideoplayer.TextureRender", "com_bytedance_android_shopping_widget_ecvideoplayer_TextureRender_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPlayer(ECVideoPlayer videoPlayer) {
        Intrinsics.checkNotNullParameter(videoPlayer, "videoPlayer");
        this.b = videoPlayer;
        C20268714Ck c20268714Ck = this.f;
        int i = videoPlayer.i;
        int i2 = videoPlayer.j;
        if (c20268714Ck.LIZJ != i2 || c20268714Ck.LIZIZ != i) {
            c20268714Ck.LIZJ = i2;
            c20268714Ck.LIZIZ = i;
            c20268714Ck.LIZ.requestLayout();
        }
        if (this.a) {
            Surface surface = this.d;
            Intrinsics.checkNotNull(surface);
            videoPlayer.LJIIIIZZ(surface);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r9, int r10) {
        /*
            r8 = this;
            X.14Ck r1 = r8.f
            int r7 = r8.g
            r1.getClass()
            int r6 = android.view.View.MeasureSpec.getSize(r9)
            int r5 = android.view.View.MeasureSpec.getSize(r10)
            int r0 = r1.LIZIZ
            float r4 = (float) r0
            int r0 = r1.LIZJ
            float r0 = (float) r0
            float r4 = r4 / r0
            float r3 = (float) r6
            float r2 = (float) r5
            float r1 = r3 / r2
            if (r7 == 0) goto L62
            r0 = 1
            if (r7 != r0) goto L25
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L66
        L23:
            float r2 = r2 * r4
            int r6 = (int) r2
        L25:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2.<init>(r1, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r8.setMeasuredDimension(r1, r0)
            return
        L62:
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L23
        L66:
            float r3 = r3 / r4
            int r5 = (int) r3
            goto L25
        L69:
            super.onMeasure(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.TextureViewSurfaceTextureListenerC20268614Cj.onMeasure(int, int):void");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        if (!this.a) {
            this.c = surfaceTexture;
            Surface surface = new Surface(this.c);
            this.d = surface;
            this.a = true;
            ECVideoPlayer eCVideoPlayer = this.b;
            if (eCVideoPlayer != null) {
                Intrinsics.checkNotNull(surface);
                eCVideoPlayer.LJIIIIZZ(surface);
            }
            C20216713wo c20216713wo = this.e;
            if (c20216713wo != null) {
                Surface surface2 = this.d;
                Intrinsics.checkNotNull(surface2);
                c20216713wo.LIZ(surface2);
            }
        }
    }
}
