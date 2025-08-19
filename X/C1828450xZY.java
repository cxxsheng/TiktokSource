package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.video.IVideoSink;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828450xZY extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Function0<TextureView> c;
    public final Function0<SurfaceView> d;
    public IVideoSink e;
    public String f;
    public boolean g;
    public final long h;

    public final boolean getUseSurface() {
        return this.g;
    }

    public final SurfaceView getSurfaceView() {
        return (SurfaceView) this.b.getValue();
    }

    public final TextureView getTextureView() {
        return (TextureView) this.a.getValue();
    }

    public final SurfaceView getInnerSurfaceView() {
        if (XrUseSurfaceViewExp.LIZJ()) {
            View childAt = getChildAt(0);
            if (childAt instanceof SurfaceView) {
                return (SurfaceView) childAt;
            }
            return null;
        }
        return getSurfaceView();
    }

    public final TextureView getInnerTextureView() {
        if (XrUseSurfaceViewExp.LIZJ()) {
            View childAt = getChildAt(0);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            return null;
        }
        return getTextureView();
    }

    public final VideoCanvas getLocalVideoCanvas() {
        if (XrUseSurfaceViewExp.LIZJ()) {
            if (this.g) {
                View childAt = getChildAt(0);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.SurfaceView");
                return new VideoCanvas((SurfaceView) childAt, 1);
            }
            View childAt2 = getChildAt(0);
            Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.view.TextureView");
            return new VideoCanvas((TextureView) childAt2, 1);
        }
        if (this.g) {
            return new VideoCanvas(getSurfaceView(), 1);
        }
        return new VideoCanvas(getTextureView(), 1);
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.XrDisplayView", "com_bytedance_android_xr_xrsdk_api_model_XrDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1828450xZY(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(context, 228));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(context, 226));
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(context, 229);
        this.c = aLambdaS867S0100000_36;
        ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(context, 227);
        this.d = aLambdaS867S0100000_362;
        this.h = 200L;
        if (XrUseSurfaceViewExp.LIZJ()) {
            if (this.g) {
                addView((View) aLambdaS867S0100000_362.invoke());
                return;
            } else {
                addView((View) aLambdaS867S0100000_36.invoke());
                return;
            }
        }
        if (this.g) {
            addView(getSurfaceView());
        } else {
            addView(getTextureView());
        }
    }

    public final void LIZ(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.g) {
            if (getSurfaceView().getParent() != null) {
                ViewParent parent = getSurfaceView().getParent();
                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, getSurfaceView());
                }
            }
            addView(getSurfaceView(), 0);
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, getTextureView());
                return;
            } else {
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0xZX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1828450xZY c1828450xZY = this.a;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1828450xZY, c1828450xZY.getTextureView());
                    }
                }, this.h);
                return;
            }
        }
        if (getTextureView().getParent() != null) {
            ViewParent parent2 = getTextureView().getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, getTextureView());
            }
        }
        addView(getTextureView(), 0);
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, getSurfaceView());
        } else {
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0xZZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1828450xZY c1828450xZY = this.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1828450xZY, c1828450xZY.getSurfaceView());
                }
            }, this.h);
        }
    }

    public final Pair<IVideoSink, String> LIZJ(boolean z, boolean z2) {
        if (!XrUseSurfaceViewExp.LIZ() || this.g == z) {
            return null;
        }
        this.g = z;
        LIZ(z2);
        return TuplesKt.to(this.e, this.f);
    }

    public final VideoCanvas LIZIZ(boolean z, boolean z2) {
        SurfaceView surfaceView;
        TextureView textureView;
        if (!XrUseSurfaceViewExp.LIZ() || this.g == z) {
            return null;
        }
        this.g = z;
        if (XrUseSurfaceViewExp.LIZJ()) {
            if (this.g) {
                addView(this.d.invoke(), 0);
                if (z2) {
                    View childAt = getChildAt(1);
                    if ((childAt instanceof TextureView) && (textureView = (TextureView) childAt) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, textureView);
                        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
                        if (surfaceTexture != null) {
                            surfaceTexture.release();
                        }
                    }
                } else {
                    TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0PHF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TextureView textureView2;
                            View childAt2 = this.a.getChildAt(1);
                            if ((childAt2 instanceof TextureView) && (textureView2 = (TextureView) childAt2) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, textureView2);
                                SurfaceTexture surfaceTexture2 = textureView2.getSurfaceTexture();
                                if (surfaceTexture2 != null) {
                                    surfaceTexture2.release();
                                }
                            }
                        }
                    }, this.h);
                }
            } else {
                addView(this.c.invoke(), 0);
                if (z2) {
                    View childAt2 = getChildAt(1);
                    if ((childAt2 instanceof SurfaceView) && (surfaceView = (SurfaceView) childAt2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, surfaceView);
                        surfaceView.getHolder().getSurface().release();
                    }
                } else {
                    TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0PHE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SurfaceView surfaceView2;
                            View childAt3 = this.a.getChildAt(1);
                            if ((childAt3 instanceof SurfaceView) && (surfaceView2 = (SurfaceView) childAt3) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, surfaceView2);
                                surfaceView2.getHolder().getSurface().release();
                            }
                        }
                    }, this.h);
                }
            }
        } else {
            LIZ(z2);
        }
        return getLocalVideoCanvas();
    }
}
