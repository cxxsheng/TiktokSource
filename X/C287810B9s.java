package X;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0B9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287810B9s extends FrameLayout {
    public boolean a;
    public boolean b;
    public boolean c;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawingOrderEnabled(boolean z) {
        super.setChildrenDrawingOrderEnabled(z);
    }

    public void setTouchEnabled(boolean z) {
        this.a = z;
    }

    public C287810B9s(Context context) {
        super(context);
        this.a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.a) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (isChildrenDrawingOrderEnabled() && this.c && (view instanceof C1049303wm)) {
            this.c = false;
        }
    }

    public void setDrawAnimationViewToFront(boolean z) {
        if (isChildrenDrawingOrderEnabled()) {
            this.b = z;
            invalidate();
            return;
        }
        throw new IllegalStateException("please invoke setChildrenDrawingOrderEnabled(true) first");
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
                CatcherTrace.reportThrowable(e, "c.b.sce.v.NavigationFrameLayout", "com_bytedance_scene_view_NavigationFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.b && this.c) {
            if (i2 == i - 1) {
                return 0;
            }
            return i2 + 1;
        }
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (!isChildrenDrawingOrderEnabled()) {
            return;
        }
        Class<?> cls = view.getClass();
        if (cls != FrameLayout.class && cls != LinearLayout.class && cls != RelativeLayout.class && (view instanceof C1049303wm)) {
            if (i == 0) {
                if (!this.c) {
                    this.c = true;
                    return;
                }
                throw new IllegalStateException("AnimationContainerLayout is already added");
            }
            throw new IllegalArgumentException("AnimationContainerLayout should add to 0");
        }
        if (!this.c || i != 0) {
        } else {
            throw new IllegalArgumentException("only AnimationContainerLayout can be added to 0");
        }
    }
}
