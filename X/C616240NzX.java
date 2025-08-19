package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616240NzX extends FrameLayout {
    public static final int f = C357840Dtj.LIZIZ(10) / 2;
    public final View a;
    public final C616250NzY b;
    public final int c;
    public final int d;
    public final Paint e;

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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.wi.po.ArrowViewWrapper", "com_bytedance_android_ec_store_window_popup_ArrowViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int height;
        float f2;
        float height2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.c == 0) {
            return;
        }
        C616250NzY c616250NzY = this.b;
        boolean z = c616250NzY.LIZ;
        int i = c616250NzY.LIZIZ - (this.d / 2);
        int i2 = c616250NzY.LIZLLL;
        int i3 = f;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i, i2 + i3), ((canvas.getWidth() - this.d) - this.b.LIZLLL) - i3);
        if (z) {
            height = this.c;
            f2 = this.b.LJ;
        } else {
            height = canvas.getHeight() - this.c;
            f2 = -this.b.LJ;
        }
        float f3 = iCoerceAtMost;
        float f4 = height;
        PointF pointF = new PointF(f3, f4);
        pointF.offset(0.0f, f2);
        PointF pointF2 = new PointF(f3 + this.d, f4);
        pointF2.offset(0.0f, f2);
        float f5 = (pointF.x + pointF2.x) / 2.0f;
        if (z) {
            height2 = this.b.LJ;
        } else {
            height2 = canvas.getHeight() - this.b.LJ;
        }
        PointF pointF3 = new PointF(f5, height2);
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        float f6 = pointF3.x;
        float f7 = f6 - pointF.x;
        float f8 = f7 / 2;
        float f9 = f7 / 4;
        float f10 = pointF3.y;
        path.cubicTo(f6 - f8, pointF.y, f6 - f9, f10, f6, f10);
        float f11 = pointF3.x;
        float f12 = pointF2.y;
        path.cubicTo(f11 + f9, pointF3.y, f11 + f8, f12, pointF2.x, f12);
        path.close();
        canvas.drawPath(path, this.e);
    }

    public C616240NzX(View view, C616250NzY c616250NzY) {
        super(view.getContext());
        this.a = view;
        this.b = c616250NzY;
        int i = c616250NzY.LJFF;
        this.c = i;
        this.d = i * 3;
        Paint paint = new Paint();
        paint.setColor(c616250NzY.LIZJ);
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.FILL);
        this.e = paint;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        super.measureChildWithMargins(view, i, i2, i3, i4);
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.a.getMeasuredWidth(), this.d + (this.b.LIZLLL * 2) + f);
        setMinimumWidth(iCoerceAtLeast);
        if (view != null) {
            view.setMinimumWidth(iCoerceAtLeast);
        }
    }
}
