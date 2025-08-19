package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.widget.CropStrategy;
import defpackage.v2;

/* renamed from: X.1GtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350701GtF extends ViewGroup implements C1HSV, InterfaceC2350691GtE {
    public C2350711GtG a;
    public C915600ZpD b;
    public ImageView c;
    public View d;

    @Override // X.C1HSV
    public final void LIZIZ() {
    }

    @Override // X.C1HSV
    public final void LJ() {
    }

    public InterfaceC2350691GtE getGestureTargetView() {
        return this;
    }

    public View getGestureView() {
        return this;
    }

    @Override // X.C1HSV
    public ViewGroup getVideoContainer() {
        return this;
    }

    @Override // X.C1HSV
    public View getBlackCoverView() {
        return this.d;
    }

    @Override // X.C1HSV
    public InterfaceC2362221HSf getVideoView() {
        return this.b;
    }

    @Override // X.C1HSV
    public final boolean LIZ() {
        return this.a.LJIILJJIL;
    }

    public float getCenterCropScaleFactor() {
        return this.a.LIZ();
    }

    public float getCenterInsideScaleFactor() {
        this.a.getClass();
        return 1.0f;
    }

    @Override // X.C1HSV
    public int getTextureLayout() {
        return this.a.LJIIIZ;
    }

    @Override // X.C1HSV
    public int getVideoHeight() {
        return this.a.LIZJ;
    }

    @Override // X.C1HSV
    public int getVideoWidth() {
        return this.a.LIZIZ;
    }

    @Override // X.C1HSV
    public final void LJFF() {
        if (this.c.getVisibility() != 8) {
            this.c.setVisibility(8);
            this.c.setImageBitmap(null);
        }
    }

    @Override // X.C1HSV
    public int getVideoViewMarginTop() {
        if (this.b != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            }
            return -1;
        }
        return -1;
    }

    public RectF getViewRect() {
        C2350711GtG c2350711GtG = this.a;
        c2350711GtG.getClass();
        return new RectF(c2350711GtG.LIZLLL(), c2350711GtG.LJ(), c2350711GtG.LIZLLL() + (c2350711GtG.LIZ.getWidth() * c2350711GtG.LIZ.getScaleX()), c2350711GtG.LJ() + (c2350711GtG.LIZ.getHeight() * c2350711GtG.LIZ.getScaleY()));
    }

    @Override // X.C1HSV
    public final void LIZLLL(int i) {
        this.a.LJII(i);
    }

    @Override // X.C1HSV
    public void setOptimizeBlackSide(boolean z) {
        this.a.LJIIL = z;
    }

    @Override // X.C1HSV
    public void setOptimizeNormalFillScreen(boolean z) {
        this.a.LJIILIIL = z;
    }

    public void setResizeListener(InterfaceC2350731GtI interfaceC2350731GtI) {
        this.a.getClass();
    }

    public void setRotatable(boolean z) {
        this.a.getClass();
    }

    public void setScalable(boolean z) {
        this.a.getClass();
    }

    public void setTranslatable(boolean z) {
        this.a.getClass();
    }

    @Override // X.C1HSV
    public void setZoomingEnabled(boolean z) {
        this.a.LJIILJJIL = z;
    }

    @Override // X.C1HSV
    public final void LIZJ(Bitmap bitmap) {
        if (bitmap != null) {
            this.c.setImageBitmap(bitmap);
            this.c.setVisibility(0);
        }
    }

    @Override // X.C1HSV
    public void setTextureLayout(int i) {
        C2350711GtG c2350711GtG = this.a;
        if (c2350711GtG.LJIIIZ != i) {
            c2350711GtG.LJIIIZ = i;
            c2350711GtG.LIZ.requestLayout();
        }
    }

    @Override // X.C1HSV
    public void setCropStrategy(CropStrategy cropStrategy) {
        C2350711GtG c2350711GtG = this.a;
        if (cropStrategy != c2350711GtG.LJIIJ) {
            c2350711GtG.LJIIJ = cropStrategy;
            c2350711GtG.LJIIJJI = null;
            c2350711GtG.LIZ.requestLayout();
        }
    }

    public void setMaxScaleFactor(float f) {
        C2350711GtG c2350711GtG = this.a;
        c2350711GtG.getClass();
        if (!Float.isNaN(f) && f >= 0.0f && f <= Float.MAX_VALUE) {
            c2350711GtG.LJII = f;
        }
    }

    public void setMinScaleFactor(float f) {
        C2350711GtG c2350711GtG = this.a;
        c2350711GtG.getClass();
        if (!Float.isNaN(f) && f >= 0.0f && f <= Float.MAX_VALUE) {
            c2350711GtG.LJIIIIZZ = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.SurfaceContainerLayout", "com_ss_android_videoshop_mediaview_SurfaceContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2350701GtF(Context context) {
        super(context);
        setClipChildren(false);
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.a = new C2350711GtG(this, this);
        C915600ZpD c915600ZpD = new C915600ZpD(context);
        this.b = c915600ZpD;
        c915600ZpD.getHolder();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.b, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        layoutParams2.gravity = 17;
        addView(this.d, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        layoutParams3.gravity = 17;
        addView(imageView, layoutParams3);
    }

    @Override // X.C1HSV
    public final void setVideoSize(int i, int i2) {
        this.a.LJIIIIZZ(i, i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widthMeasureSpec:");
        sb.append(View.MeasureSpec.toString(i));
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("heightMeasureSpec:");
        sb2.append(View.MeasureSpec.toString(i2));
        StringBuilderCache.release(sb2);
        Pair<Integer, Integer> pairLJFF = this.a.LJFF(i, i2, getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom());
        setMeasuredDimension(((Integer) pairLJFF.first).intValue(), ((Integer) pairLJFF.second).intValue());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5).layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
    }
}
