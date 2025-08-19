package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04H0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04H0 extends View {
    public static final float s;

    /* renamed from: t, reason: collision with root package name */
    public static final float f1166t;
    public final Path a;
    public float b;
    public final C04H1 c;
    public final C04H1 d;
    public final C04H2 e;
    public final C04H2 f;
    public final Lazy g;
    public final PointF h;
    public final PointF i;
    public final PointF j;
    public final PointF k;
    public final PointF l;

    /* renamed from: m, reason: collision with root package name */
    public final PointF f1167m;
    public final PointF n;
    public final PointF o;
    public float p;
    public float q;
    public AnimatorSet r;

    public final AnimatorSet getAnimationSet() {
        return this.r;
    }

    public final PointF getBottomLeftPoint() {
        return this.f1167m;
    }

    public final C04H1 getBottomLine() {
        return this.d;
    }

    public final PointF getBottomRightPoint() {
        return this.l;
    }

    public final float getControlPointOffset() {
        return this.p;
    }

    public final PointF getLeftBottomPoint() {
        return this.n;
    }

    public final C04H2 getLeftLine() {
        return this.e;
    }

    public final PointF getLeftTopPoint() {
        return this.o;
    }

    public final float getOffset() {
        return this.q;
    }

    public final Path getPath() {
        return this.a;
    }

    public final float getRadius() {
        return this.b;
    }

    public final PointF getRightBottomPointF() {
        return this.k;
    }

    public final C04H2 getRightLine() {
        return this.f;
    }

    public final PointF getRightTopPoint() {
        return this.j;
    }

    public final PointF getTopLeftPoint() {
        return this.h;
    }

    public final C04H1 getTopLine() {
        return this.c;
    }

    public final PointF getTopRightPoint() {
        return this.i;
    }

    private final Paint getCirclePaint() {
        return (Paint) this.g.getValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    static {
        C04H6.LIZ(2.5d);
        s = 0.55191505f;
        f1166t = C04H6.LIZ(14.5d);
    }

    public final void setAnimationSet(AnimatorSet animatorSet) {
        this.r = animatorSet;
    }

    public final void setControlPointOffset(float f) {
        this.p = f;
    }

    public final void setOffset(float f) {
        this.q = f;
    }

    public final void setRadius(float f) {
        this.b = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.ui.ent.VisionSearchCircleTransitionView", "com_ss_android_ugc_aweme_visionsearch_ui_entrance_VisionSearchCircleTransitionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04H0(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Path();
        float f = f1166t;
        this.b = f;
        this.c = new C04H1(-f, f);
        float f2 = this.b;
        this.d = new C04H1(f2, f2);
        float f3 = this.b;
        this.e = new C04H2(-f3, f3);
        float f4 = this.b;
        this.f = new C04H2(f4, f4);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(903));
        this.h = new PointF();
        this.i = new PointF();
        this.j = new PointF();
        this.k = new PointF();
        this.l = new PointF();
        this.f1167m = new PointF();
        this.n = new PointF();
        this.o = new PointF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.reset();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        PointF pointF = this.h;
        PointF pointF2 = this.c.LIZIZ;
        pointF.set(pointF2.x - this.q, pointF2.y);
        PointF pointF3 = this.i;
        PointF pointF4 = this.c.LIZIZ;
        pointF3.set(pointF4.x + this.q, pointF4.y);
        PointF pointF5 = this.j;
        PointF pointF6 = this.f.LIZIZ;
        pointF5.set(pointF6.x, pointF6.y - this.q);
        PointF pointF7 = this.k;
        PointF pointF8 = this.f.LIZIZ;
        pointF7.set(pointF8.x, pointF8.y + this.q);
        PointF pointF9 = this.l;
        PointF pointF10 = this.d.LIZIZ;
        pointF9.set(pointF10.x + this.q, pointF10.y);
        PointF pointF11 = this.f1167m;
        PointF pointF12 = this.d.LIZIZ;
        pointF11.set(pointF12.x - this.q, pointF12.y);
        PointF pointF13 = this.o;
        PointF pointF14 = this.e.LIZIZ;
        pointF13.set(pointF14.x, pointF14.y - this.q);
        PointF pointF15 = this.n;
        PointF pointF16 = this.e.LIZIZ;
        pointF15.set(pointF16.x, pointF16.y + this.q);
        C04H1 c04h1 = this.c;
        PointF pointF17 = c04h1.LIZJ;
        float f = this.b;
        float f2 = this.p;
        float f3 = f * f2;
        pointF17.x = f3;
        C04H2 c04h2 = this.f;
        float f4 = (-f) * f2;
        c04h2.LIZ.y = f4;
        c04h2.LIZJ.y = f3;
        C04H1 c04h12 = this.d;
        c04h12.LIZJ.x = f3;
        c04h12.LIZ.x = f4;
        C04H2 c04h22 = this.e;
        c04h22.LIZJ.y = f3;
        c04h22.LIZ.y = f4;
        c04h1.LIZ.x = f4;
        Path path = this.a;
        PointF pointF18 = this.i;
        path.moveTo(pointF18.x, pointF18.y);
        C04H3.LIZ(path, this.c.LIZJ, this.f.LIZ, this.j);
        PointF pointF19 = this.k;
        path.moveTo(pointF19.x, pointF19.y);
        C04H3.LIZ(path, this.f.LIZJ, this.d.LIZJ, this.l);
        PointF pointF20 = this.f1167m;
        path.moveTo(pointF20.x, pointF20.y);
        C04H3.LIZ(path, this.d.LIZ, this.e.LIZJ, this.n);
        PointF pointF21 = this.o;
        path.moveTo(pointF21.x, pointF21.y);
        C04H3.LIZ(path, this.e.LIZ, this.c.LIZ, this.h);
        canvas.drawPath(this.a, getCirclePaint());
    }
}
