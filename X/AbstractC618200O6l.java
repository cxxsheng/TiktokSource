package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC618200O6l extends AbsLunaMinibarView {
    public static final float j = C618210O6m.LIZIZ(13.0f);
    public static final float k = C618210O6m.LIZIZ(5.0f);
    public static final float l = C618210O6m.LIZIZ(5.0f);

    /* renamed from: m, reason: collision with root package name */
    public static final float f1904m = C618210O6m.LIZIZ(0.0f);
    public static final float n = C618210O6m.LIZIZ(4.0f);
    public static final float o = C618210O6m.LIZIZ(2.0f);
    public static final float p = C618210O6m.LIZIZ(5.0f);
    public static final float q = C618210O6m.LIZIZ(3.0f);
    public static final float r = C618210O6m.LIZIZ(7.0f);
    public static final float s = C618210O6m.LIZIZ(0.0f);
    public int b;
    public int c;
    public final Paint d;
    public final Path e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public void setPlayListClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
    }

    private final PointF getMArcStart() {
        return getMCornerEnd();
    }

    private final PointF getMArcStart2() {
        return getMArcEnd();
    }

    private final PointF getMCornerStart2() {
        return getMArcEnd2();
    }

    private final PointF getMArcEndHandle() {
        return C618210O6m.LIZ(getMArcEnd(), -r, s);
    }

    private final PointF getMArcEndHandle2() {
        return C618210O6m.LIZ(getMArcEnd2(), -p, -q);
    }

    private final PointF getMArcStartHandle() {
        return C618210O6m.LIZ(getMArcStart(), p, -q);
    }

    private final PointF getMArcStartHandle2() {
        return C618210O6m.LIZ(getMArcStart2(), r, s);
    }

    private final PointF getMCornerEnd() {
        return C618210O6m.LIZ(getMCornerStart(), j, -k);
    }

    private final PointF getMCornerEnd2() {
        return C618210O6m.LIZ(getMCornerStart2(), j, k);
    }

    private final PointF getMCornerEndHandle() {
        return C618210O6m.LIZ(getMCornerEnd(), -n, o);
    }

    private final PointF getMCornerEndHandle2() {
        return C618210O6m.LIZ(getMCornerEnd2(), -l, -f1904m);
    }

    private final PointF getMCornerStartHandle() {
        return C618210O6m.LIZ(getMCornerStart(), l, f1904m);
    }

    private final PointF getMCornerStartHandle2() {
        return C618210O6m.LIZ(getMCornerStart2(), n, o);
    }

    private final PointF getMCornerStart() {
        return new PointF(this.f, this.g + this.i + C618210O6m.LIZIZ(2.0f));
    }

    private final PointF getMArcEnd() {
        PointF mCornerStart = getMCornerStart();
        PointF pointF = new PointF(this.h / 2, -this.g);
        Intrinsics.checkNotNullParameter(mCornerStart, "<this>");
        return new PointF(mCornerStart.x + pointF.x, mCornerStart.y + pointF.y);
    }

    private final PointF getMArcEnd2() {
        PointF mArcStart2 = getMArcStart2();
        PointF pointF = new PointF((this.h / 2) - j, this.g - k);
        Intrinsics.checkNotNullParameter(mArcStart2, "<this>");
        return new PointF(mArcStart2.x + pointF.x, mArcStart2.y + pointF.y);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.min122.dis33", "com_ss_android_ugc_aweme_dsp_minibar_DiscBezierView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.miniluna.AbsLunaMinibarView
    public void setBackGroundColor(int i) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.min122.dis33", "sebacgrocol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            this.d.setColor(((Number) objCreateFailure).intValue());
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = this.e;
        path.moveTo(getMCornerStart().x, getMCornerStart().y);
        path.rCubicTo(C618210O6m.LIZJ(getMCornerStartHandle(), getMCornerStart()).x, C618210O6m.LIZJ(getMCornerStartHandle(), getMCornerStart()).y, C618210O6m.LIZJ(getMCornerEndHandle(), getMCornerStart()).x, C618210O6m.LIZJ(getMCornerEndHandle(), getMCornerStart()).y, C618210O6m.LIZJ(getMCornerEnd(), getMCornerStart()).x, C618210O6m.LIZJ(getMCornerEnd(), getMCornerStart()).y);
        path.rCubicTo(C618210O6m.LIZJ(getMArcStartHandle(), getMArcStart()).x, C618210O6m.LIZJ(getMArcStartHandle(), getMArcStart()).y, C618210O6m.LIZJ(getMArcEndHandle(), getMArcStart()).x, C618210O6m.LIZJ(getMArcEndHandle(), getMArcStart()).y, C618210O6m.LIZJ(getMArcEnd(), getMArcStart()).x, C618210O6m.LIZJ(getMArcEnd(), getMArcStart()).y);
        path.rCubicTo(C618210O6m.LIZJ(getMArcStartHandle2(), getMArcStart2()).x, C618210O6m.LIZJ(getMArcStartHandle2(), getMArcStart2()).y, C618210O6m.LIZJ(getMArcEndHandle2(), getMArcStart2()).x, C618210O6m.LIZJ(getMArcEndHandle2(), getMArcStart2()).y, C618210O6m.LIZJ(getMArcEnd2(), getMArcStart2()).x, C618210O6m.LIZJ(getMArcEnd2(), getMArcStart2()).y);
        path.rCubicTo(C618210O6m.LIZJ(getMCornerStartHandle2(), getMCornerStart2()).x, C618210O6m.LIZJ(getMCornerStartHandle2(), getMCornerStart2()).y, C618210O6m.LIZJ(getMCornerEndHandle2(), getMCornerStart2()).x, C618210O6m.LIZJ(getMCornerEndHandle2(), getMCornerStart2()).y, C618210O6m.LIZJ(getMCornerEnd2(), getMCornerStart2()).x, C618210O6m.LIZJ(getMCornerEnd2(), getMCornerStart2()).y);
        canvas.drawPath(path, this.d);
        this.e.lineTo(this.b, getMCornerStart().y);
        this.e.lineTo(this.b, this.c);
        this.e.lineTo(0.0f, this.c);
        this.e.lineTo(0.0f, getMCornerStart().y);
        this.e.lineTo(getMCornerStart().x, getMCornerStart().y);
        canvas.drawPath(this.e, this.d);
        this.e.close();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC618200O6l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC618200O6l(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.d = paint;
        this.e = new Path();
        this.f = C618210O6m.LIZIZ(12.0f);
        this.g = C618210O6m.LIZIZ(10.0f);
        this.h = C618210O6m.LIZIZ(60.0f);
        float fLIZIZ = C618210O6m.LIZIZ(16.0f);
        this.i = fLIZIZ;
        setWillNotDraw(false);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0612c8));
        paint.setShadowLayer(fLIZIZ, 0.0f, -1.0f, 369098752);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
    }
}
