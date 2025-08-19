package X;

import Y.AUListenerS40S0110000_47;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.1CIv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2232381CIv extends FrameLayout {
    public final RectF a;
    public final Path b;
    public final RectF c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Rect g;
    public Rect h;
    public float i;
    public final Rect j;
    public final C838340Wnt k;
    public final C838340Wnt l;

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.edi.ges.ClipFrameLayout", "com_ss_android_ugc_aweme_im_business_mediaselectpage_edit_gesture_ClipFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC2232381CIv(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new RectF();
        this.b = new Path();
        this.c = new RectF();
        this.d = false;
        this.e = false;
        this.f = false;
        this.j = new Rect();
        this.k = new C838340Wnt(new Rect());
        this.l = new C838340Wnt(new Rect());
    }

    public boolean LIZ(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public AbstractC2232381CIv(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new RectF();
        this.b = new Path();
        this.c = new RectF();
        this.d = false;
        this.e = false;
        this.f = false;
        this.j = new Rect();
        this.k = new C838340Wnt(new Rect());
        this.l = new C838340Wnt(new Rect());
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean zLIZ;
        if (this.f) {
            canvas.save();
            canvas.clipRect(this.c);
            if (this.e) {
                canvas.save();
                canvas.clipPath(this.b);
                zLIZ = LIZ(canvas, view, j);
                canvas.restore();
            } else if (this.d) {
                canvas.save();
                canvas.clipRect(this.a);
                zLIZ = LIZ(canvas, view, j);
                canvas.restore();
            } else {
                zLIZ = LIZ(canvas, view, j);
            }
            canvas.restore();
            return zLIZ;
        }
        if (this.e) {
            canvas.save();
            canvas.clipPath(this.b);
            boolean zLIZ2 = LIZ(canvas, view, j);
            canvas.restore();
            return zLIZ2;
        }
        if (this.d) {
            canvas.save();
            canvas.clipRect(this.a);
            boolean zLIZ3 = LIZ(canvas, view, j);
            canvas.restore();
            return zLIZ3;
        }
        return LIZ(canvas, view, j);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.j.set(0, 0, getWidth(), getHeight());
    }

    public final Animator LIZIZ(Rect rect, Rect rect2, float f, boolean z) {
        this.g = new Rect(rect);
        this.h = new Rect(rect2);
        this.i = f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS40S0110000_47(this, z, 2));
        return valueAnimatorOfFloat;
    }
}
