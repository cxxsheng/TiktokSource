package X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289660BGv extends FrameLayout {
    public float a;
    public float b;
    public float c;
    public float d;

    public final float getLeftBottomRadius() {
        return this.c;
    }

    public final float getLeftTopRadius() {
        return this.a;
    }

    public final float getRightBottomRadius() {
        return this.d;
    }

    public final float getRightTopRadius() {
        return this.b;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        throw null;
    }

    public final void setLeftBottomRadius(float f) {
        this.c = f;
        invalidate();
    }

    public final void setLeftTopRadius(float f) {
        this.a = f;
        invalidate();
    }

    public final void setRightBottomRadius(float f) {
        this.d = f;
        invalidate();
    }

    public final void setRightTopRadius(float f) {
        this.b = f;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.adapterclass.RoundFrameLayoutLite", "com_bytedance_adapterclass_RoundFrameLayoutLite_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
