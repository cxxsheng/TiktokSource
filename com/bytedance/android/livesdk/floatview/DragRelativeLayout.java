package com.bytedance.android.livesdk.floatview;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DragRelativeLayout extends RelativeLayout {
    public ViewDragHelper a;
    public View b;
    public boolean c;
    public boolean d;
    public ViewDragHelper.Callback e;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.b = getChildAt(0);
    }

    public final boolean LIZ(MotionEvent event) {
        int left;
        int top;
        int right;
        int bottom;
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.b;
        if (view != null) {
            left = view.getLeft();
        } else {
            left = 0;
        }
        View view2 = this.b;
        if (view2 != null) {
            top = view2.getTop();
        } else {
            top = 0;
        }
        View view3 = this.b;
        if (view3 != null) {
            right = view3.getRight();
        } else {
            right = 0;
        }
        View view4 = this.b;
        if (view4 != null) {
            bottom = view4.getBottom();
        } else {
            bottom = 0;
        }
        if (event.getX() < left || event.getX() > right || event.getY() < top || event.getY() > bottom || !this.d) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zLIZ = LIZ(event);
        this.c = zLIZ;
        if (zLIZ) {
            ViewDragHelper viewDragHelper = this.a;
            if (viewDragHelper != null) {
                zOnInterceptTouchEvent = viewDragHelper.shouldInterceptTouchEvent(event);
            } else {
                zOnInterceptTouchEvent = false;
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.dra65", "com_bytedance_android_livesdk_floatview_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.c) {
            try {
                ViewDragHelper viewDragHelper = this.a;
                if (viewDragHelper != null) {
                    viewDragHelper.processTouchEvent(event);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.dra65", "com_bytedance_android_livesdk_floatview_DragRelativeLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.flo2.dra65", "com_bytedance_android_livesdk_floatview_DragRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = ViewDragHelper.create(this, 1.0f, new ViewDragHelper.Callback() { // from class: X.0BH3
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                ViewDragHelper.Callback callback = this.LIZ.e;
                if (callback != null) {
                    callback.getViewHorizontalDragRange(child);
                }
                return this.LIZ.getMeasuredWidth() - child.getMeasuredWidth();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                ViewDragHelper.Callback callback = this.LIZ.e;
                if (callback != null) {
                    callback.getViewVerticalDragRange(child);
                }
                return this.LIZ.getMeasuredHeight() - child.getMeasuredHeight();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                ViewDragHelper.Callback callback = this.LIZ.e;
                if (callback != null) {
                    callback.tryCaptureView(view, i);
                }
                if (view == this.LIZ.b) {
                    return true;
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                ViewDragHelper.Callback callback = this.LIZ.e;
                if (callback != null) {
                    callback.onViewReleased(releasedChild, f, f2);
                }
                super.onViewReleased(releasedChild, f, f2);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                ViewDragHelper.Callback callback = this.LIZ.e;
                if (callback != null) {
                    callback.clampViewPositionHorizontal(child, i, i2);
                }
                if (i > this.LIZ.getWidth() - child.getWidth()) {
                    return this.LIZ.getWidth() - child.getWidth();
                }
                if (i < 0) {
                    return 0;
                }
                return i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                ViewDragHelper.Callback callback = this.LIZ.e;
                if (callback != null) {
                    callback.clampViewPositionVertical(child, i, i2);
                }
                if (i > this.LIZ.getHeight() - child.getHeight()) {
                    return this.LIZ.getHeight() - child.getHeight();
                }
                if (i < 0) {
                    return 0;
                }
                return i;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                ViewDragHelper.Callback callback = this.LIZ.e;
                if (callback != null) {
                    callback.onViewPositionChanged(changedView, i, i2, i3, i4);
                }
                int measuredWidth = (this.LIZ.getMeasuredWidth() - i) - changedView.getMeasuredWidth();
                int measuredHeight = (this.LIZ.getMeasuredHeight() - i2) - changedView.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = changedView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(i, i2, measuredWidth, measuredHeight);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(changedView, marginLayoutParams);
                super.onViewPositionChanged(changedView, i, i2, i3, i4);
            }
        });
    }
}
