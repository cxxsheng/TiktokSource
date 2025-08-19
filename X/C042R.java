package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.042R, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C042R extends RecyclerView implements C042T {
    public float a;
    public boolean b;

    public void setDrawerSlideOperation(C042S c042s) {
    }

    public void setEnable(boolean z) {
        this.b = z;
    }

    public void setMaxItem(float f) {
        this.a = f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getAction();
        if (getParent() instanceof ViewGroup) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.MaxWidthSupportRecyclerView", "com_bytedance_android_livesdk_chatroom_ui_MaxWidthSupportRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float f = this.a;
        int i3 = (int) f;
        float f2 = f % i3;
        if (this.b && getAdapter() != null && getAdapter().getItemCount() >= i3 && getChildCount() >= i3) {
            int measuredWidth = 0;
            for (int i4 = 0; i4 < i3; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != null) {
                    measuredWidth += childAt.getMeasuredWidth();
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        measuredWidth += marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                    }
                }
            }
            if (getAdapter().getItemCount() > i3 && f2 > 0.0f) {
                View childAt2 = getChildAt(i3);
                measuredWidth += childAt2.getMeasuredWidth() / 2;
                ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    measuredWidth += (marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin) / 2;
                }
            }
            setMeasuredDimension(measuredWidth, View.MeasureSpec.getSize(i2));
        }
    }
}
