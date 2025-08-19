package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1102904Cy extends AppCompatTextView implements ValueAnimator.AnimatorUpdateListener {
    public final int a;
    public final Paint b;
    public int c;
    public Point d;
    public Point e;

    public final void setEndPosition(Point point) {
        this.e = point;
    }

    public final void setStartPosition(Point startPosition) {
        Intrinsics.checkNotNullParameter(startPosition, "startPosition");
        this.d = startPosition;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (((Point) animation.getAnimatedValue()) != null) {
            setX(r1.x);
            setY(r1.y);
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float measuredWidth = getMeasuredWidth() / 2;
        float measuredHeight = getMeasuredHeight() / 2;
        float f = this.c;
        Paint paint = this.b;
        Intrinsics.checkNotNull(paint);
        canvas.drawCircle(measuredWidth, measuredHeight, f, paint);
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.BezierPointView", "com_ss_android_ugc_aweme_search_common_view_BezierPointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.a;
        setMeasuredDimension(i3, i3);
        this.c = this.a / 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1102904Cy(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = DuxUnitExtensionKt.dp2px(10);
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-65536);
        paint.setAntiAlias(true);
    }
}
