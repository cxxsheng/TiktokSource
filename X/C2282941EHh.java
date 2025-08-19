package X;

import android.content.Context;
import android.graphics.RectF;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.player.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282941EHh extends ViewGroup implements InterfaceC2282961EHj, InterfaceC2282991EHm {
    public final C1060903ye a;
    public View b;
    public ImageView c;
    public final C2282951EHi d;

    public View getGestureView() {
        return this;
    }

    @Override // X.InterfaceC2282961EHj
    public ViewGroup getVideoContainer() {
        return this;
    }

    @Override // X.InterfaceC2282961EHj
    public InterfaceC2282971EHk getVideoView() {
        return this.a;
    }

    public float getCenterCropScaleFactor() {
        return this.d.LIZ();
    }

    public float getCenterInsideScaleFactor() {
        this.d.getClass();
        return 1.0f;
    }

    @Override // X.InterfaceC2282961EHj
    public ScaleType getScaleType() {
        return this.d.LJII;
    }

    @Override // X.InterfaceC2282961EHj
    public View getBlackCoverView() {
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blackCoverView");
            return null;
        }
        return view;
    }

    public RectF getViewRect() {
        C2282951EHi c2282951EHi = this.d;
        c2282951EHi.getClass();
        return new RectF(c2282951EHi.LIZJ(), c2282951EHi.LIZLLL(), c2282951EHi.LIZJ() + (c2282951EHi.LIZ.getWidth() * c2282951EHi.LIZ.getScaleX()), c2282951EHi.LIZLLL() + (c2282951EHi.LIZ.getHeight() * c2282951EHi.LIZ.getScaleY()));
    }

    public void setResizeListener(InterfaceC2282981EHl interfaceC2282981EHl) {
        this.d.getClass();
    }

    public void setRotatable(boolean z) {
        this.d.getClass();
    }

    public void setScalable(boolean z) {
        this.d.getClass();
    }

    public void setTranslatable(boolean z) {
        this.d.getClass();
    }

    public void setMaxScaleFactor(float f) {
        C2282951EHi c2282951EHi = this.d;
        c2282951EHi.getClass();
        if (!Float.isNaN(f) && f >= 0.0f && f <= Float.MAX_VALUE) {
            c2282951EHi.LJIIIIZZ = f;
        }
    }

    public void setMinScaleFactor(float f) {
        C2282951EHi c2282951EHi = this.d;
        c2282951EHi.getClass();
        if (!Float.isNaN(f) && f >= 0.0f && f <= Float.MAX_VALUE) {
            c2282951EHi.LJIIIIZZ = f;
        }
    }

    @Override // X.InterfaceC2282961EHj
    public void setScaleType(ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        C2282951EHi c2282951EHi = this.d;
        c2282951EHi.getClass();
        if (c2282951EHi.LJII != scaleType) {
            c2282951EHi.LJII = scaleType;
            c2282951EHi.LIZ.requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.SurfaceContainerLayout", "com_bytedance_ies_ugc_aweme_classroom_player_SurfaceContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2282941EHh(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View view = null;
        setClipChildren(false);
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.d = new C2282951EHi(this, this);
        C1060903ye c1060903ye = new C1060903ye(context);
        this.a = c1060903ye;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(c1060903ye, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        View view2 = new View(getContext());
        this.b = view2;
        view2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        layoutParams2.gravity = 17;
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blackCoverView");
        } else {
            view = view3;
        }
        addView(view, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        layoutParams3.gravity = 17;
        addView(imageView, layoutParams3);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Pair pair;
        int i3;
        int i4;
        int i5;
        Pair<Integer, Integer> pair2;
        float fMax;
        int suggestedMinimumWidth = getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight();
        int suggestedMinimumHeight = getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom();
        C2282951EHi c2282951EHi = this.d;
        c2282951EHi.getClass();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 1073741824) {
                suggestedMinimumWidth = size;
            }
        } else {
            suggestedMinimumWidth = Math.min(suggestedMinimumWidth, size);
        }
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 1073741824) {
                suggestedMinimumHeight = size2;
            }
        } else {
            suggestedMinimumHeight = Math.min(suggestedMinimumHeight, size2);
        }
        c2282951EHi.LJFF = suggestedMinimumWidth;
        c2282951EHi.LJI = suggestedMinimumHeight;
        float fMax2 = 0.0f;
        c2282951EHi.LIZ.setTranslationX(0.0f);
        c2282951EHi.LIZ.setTranslationY(0.0f);
        c2282951EHi.LIZ.getScaleX();
        ScaleType scaleType = c2282951EHi.LJII;
        if (scaleType != ScaleType.MATCH_PARENT && (i4 = c2282951EHi.LIZIZ) > 0 && (i5 = c2282951EHi.LIZJ) > 0) {
            suggestedMinimumHeight = 0;
            if (scaleType != ScaleType.UNKNOWN && scaleType != ScaleType.CENTER_INSIDE && scaleType != ScaleType.CENTER_CROP) {
                suggestedMinimumWidth = 0;
            } else {
                if (scaleType == ScaleType.CENTER_INSIDE) {
                    pair2 = c2282951EHi.LIZIZ();
                } else {
                    int i6 = c2282951EHi.LJI;
                    float f = i6;
                    int i7 = c2282951EHi.LJFF;
                    float f2 = i7;
                    float f3 = i5;
                    float f4 = i4;
                    if (f3 / f4 > f / f2) {
                        i6 = (int) (f3 * ((f2 * 1.0f) / f4));
                    } else {
                        i7 = (int) (f4 * ((f * 1.0f) / f3));
                    }
                    pair2 = new Pair<>(Integer.valueOf(i7), Integer.valueOf(i6));
                }
                View view = c2282951EHi.LIZ;
                if (Float.isNaN(1.0f)) {
                    fMax = 0.0f;
                } else {
                    fMax = Math.max(Math.min(1.0f, c2282951EHi.LJIIIIZZ), 0.0f);
                }
                view.setScaleX(fMax);
                View view2 = c2282951EHi.LIZ;
                if (!Float.isNaN(1.0f)) {
                    fMax2 = Math.max(Math.min(1.0f, c2282951EHi.LJIIIIZZ), 0.0f);
                }
                view2.setScaleY(fMax2);
                Object first = pair2.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                suggestedMinimumWidth = ((Number) first).intValue();
                Object second = pair2.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                suggestedMinimumHeight = ((Number) second).intValue();
            }
        }
        int i8 = c2282951EHi.LIZLLL;
        if (i8 == suggestedMinimumWidth && (i3 = c2282951EHi.LJ) == suggestedMinimumHeight) {
            if (c2282951EHi.LIZ instanceof C2282941EHh) {
                int i9 = i8 + 1;
                int i10 = i3 + 1;
                c2282951EHi.LIZLLL = i9;
                c2282951EHi.LJ = i10;
                pair = new Pair(Integer.valueOf(i9), Integer.valueOf(i10));
            }
            Object first2 = pair.first;
            Intrinsics.checkNotNullExpressionValue(first2, "first");
            int iIntValue = ((Number) first2).intValue();
            Object second2 = pair.second;
            Intrinsics.checkNotNullExpressionValue(second2, "second");
            setMeasuredDimension(iIntValue, ((Number) second2).intValue());
            C1060903ye c1060903ye = this.a;
            Object first3 = pair.first;
            Intrinsics.checkNotNullExpressionValue(first3, "first");
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((Number) first3).intValue(), 1073741824);
            Object second3 = pair.second;
            Intrinsics.checkNotNullExpressionValue(second3, "second");
            c1060903ye.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((Number) second3).intValue(), 1073741824));
        }
        c2282951EHi.LIZLLL = suggestedMinimumWidth;
        c2282951EHi.LJ = suggestedMinimumHeight;
        pair = new Pair(Integer.valueOf(suggestedMinimumWidth), Integer.valueOf(suggestedMinimumHeight));
        Object first22 = pair.first;
        Intrinsics.checkNotNullExpressionValue(first22, "first");
        int iIntValue2 = ((Number) first22).intValue();
        Object second22 = pair.second;
        Intrinsics.checkNotNullExpressionValue(second22, "second");
        setMeasuredDimension(iIntValue2, ((Number) second22).intValue());
        C1060903ye c1060903ye2 = this.a;
        Object first32 = pair.first;
        Intrinsics.checkNotNullExpressionValue(first32, "first");
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(((Number) first32).intValue(), 1073741824);
        Object second32 = pair.second;
        Intrinsics.checkNotNullExpressionValue(second32, "second");
        c1060903ye2.measure(iMakeMeasureSpec2, View.MeasureSpec.makeMeasureSpec(((Number) second32).intValue(), 1073741824));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            getChildAt(i5).layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
    }
}
