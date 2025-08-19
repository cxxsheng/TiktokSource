package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.widget.CropStrategy;
import defpackage.v2;

/* renamed from: X.1GtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350681GtD extends FrameLayout implements C1HSV {
    public C2350721GtH a;
    public ImageView b;
    public View c;
    public int d;
    public int e;
    public int f;

    @Override // X.C1HSV
    public ViewGroup getVideoContainer() {
        return this;
    }

    @Override // X.C1HSV
    public View getBlackCoverView() {
        return this.c;
    }

    public InterfaceC2350691GtE getGestureTargetView() {
        return this.a;
    }

    @Override // X.C1HSV
    public int getTextureLayout() {
        return this.f;
    }

    public C2350721GtH getTextureVideoView() {
        return this.a;
    }

    @Override // X.C1HSV
    public InterfaceC2362221HSf getVideoView() {
        return this.a;
    }

    @Override // X.C1HSV
    public int getVideoHeight() {
        return this.a.getVideoHeight();
    }

    @Override // X.C1HSV
    public int getVideoWidth() {
        return this.a.getVideoWidth();
    }

    @Override // X.C1HSV
    public final boolean LIZ() {
        C2350721GtH c2350721GtH = this.a;
        if (c2350721GtH != null && c2350721GtH.i.LJIILJJIL) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSV
    public final void LJFF() {
        this.b.setVisibility(8);
        this.b.setImageBitmap(null);
    }

    @Override // X.C1HSV
    public final void LIZIZ() {
        if (Build.VERSION.SDK_INT <= 26) {
            return;
        }
        this.a.setAlpha(LJI());
    }

    @Override // X.C1HSV
    public final void LJ() {
        if (Build.VERSION.SDK_INT <= 26) {
            return;
        }
        this.a.setAlpha(LJI());
    }

    @Override // X.C1HSV
    public int getVideoViewMarginTop() {
        C2350721GtH c2350721GtH = this.a;
        if (c2350721GtH != null) {
            ViewGroup.LayoutParams layoutParams = c2350721GtH.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            }
            return -1;
        }
        return -1;
    }

    public static float LJI() {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return 1.0f;
        }
        String str = Build.MODEL;
        if (!str.equals("TAH-AN00") && !str.equals("TAH-N29") && !str.equals("RLI-AN00") && !str.equals("RLI-N29") && !str.equals("TAH-AN00m") && !str.equals("RHA-AN00m") && !str.equals("MRX-AL09") && !str.equals("MRX-AL19") && !str.equals("MRX-AN19") && !str.equals("MRX-W09") && !str.equals("IN2010") && !str.equals("SM-G9650") && !str.equals("MRX-W19")) {
            z = false;
        } else {
            z = true;
        }
        if (i == 29 && z) {
            return 1.0f;
        }
        return 0.99f;
    }

    @Override // X.C1HSV
    public void setTextureLayout(int i) {
        LIZLLL(i);
    }

    @Override // X.C1HSV
    public void setCropStrategy(CropStrategy cropStrategy) {
        this.a.setCropStrategy(cropStrategy);
    }

    @Override // X.C1HSV
    public void setOptimizeBlackSide(boolean z) {
        C2350721GtH c2350721GtH = this.a;
        if (c2350721GtH != null) {
            c2350721GtH.setOptimizeBlackSide(z);
        }
    }

    @Override // X.C1HSV
    public void setOptimizeNormalFillScreen(boolean z) {
        C2350721GtH c2350721GtH = this.a;
        if (c2350721GtH != null) {
            c2350721GtH.setOptimizeNormalFillScreen(z);
        }
    }

    @Override // X.C1HSV
    public void setZoomingEnabled(boolean z) {
        C2350721GtH c2350721GtH = this.a;
        if (c2350721GtH != null) {
            c2350721GtH.setZoomingEnabled(z);
        }
    }

    @Override // X.C1HSV
    public final void LIZJ(Bitmap bitmap) {
        if (bitmap != null) {
            this.b.setImageBitmap(bitmap);
            this.b.setVisibility(0);
        }
    }

    @Override // X.C1HSV
    public final void LIZLLL(int i) {
        this.f = i;
        C2350721GtH c2350721GtH = this.a;
        if (c2350721GtH != null) {
            c2350721GtH.i.LJII(i);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.TextureContainerLayout", "com_ss_android_videoshop_mediaview_TextureContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2350681GtD(Context context) {
        super(context);
        setClipChildren(false);
        C2350721GtH c2350721GtH = new C2350721GtH(context);
        this.a = c2350721GtH;
        c2350721GtH.setAlpha(LJI());
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.a, layoutParams);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        UIUtils.setViewVisibility(this.b, 8);
        UIUtils.setViewVisibility(this.a, 8);
        View view = new View(context);
        this.c = view;
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        addView(this.c, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // X.C1HSV
    public final void setVideoSize(int i, int i2) {
        if (this.d != i || this.e != i2) {
            this.d = i;
            this.e = i2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoSize videoWidth:");
            sb.append(i);
            sb.append(" videoHeight:");
            sb.append(i2);
            StringBuilderCache.release(sb);
            C2350721GtH c2350721GtH = this.a;
            if (c2350721GtH != null) {
                c2350721GtH.i.LJIIIIZZ(i, i2);
            }
        }
    }
}
