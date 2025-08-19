package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.04FD, reason: invalid class name */
/* loaded from: classes12.dex */
public class C04FD extends LinearLayout {
    public boolean a;
    public float b;
    public float c;
    public int d;
    public int e;
    public Paint f;

    @Override // android.view.View
    public final boolean isSelected() {
        return this.a;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (z) {
            this.f.setColor(this.d);
        } else {
            this.f.setColor(this.e);
        }
        postInvalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect rect = new Rect();
        getDrawingRect(rect);
        RectF rectF = new RectF();
        float f = rect.left;
        float f2 = this.b;
        rectF.left = f + f2;
        rectF.right = rect.right - f2;
        rectF.top = rect.top + f2;
        rectF.bottom = rect.bottom - f2;
        float f3 = this.c;
        canvas.drawRoundRect(rectF, f3, f3, this.f);
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.BorderLayout", "com_ss_android_ugc_aweme_base_ui_BorderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C04FD(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C04FD(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.b = 3.0f;
        this.c = 6.0f;
        this.d = -256;
        this.e = -1;
        setWillNotDraw(false);
        if (this.f == null) {
            Paint paint = new Paint(1);
            this.f = paint;
            paint.setColor(this.e);
        }
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.b);
    }
}
