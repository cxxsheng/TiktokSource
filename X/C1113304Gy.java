package X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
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

/* renamed from: X.04Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1113304Gy extends View {
    public static float f = C04H6.LIZ(14.5d);
    public static float g = C04H6.LIZ(5.0d);
    public static float h = C04H6.LIZ(2.0d);
    public static final float i;
    public AnimatorSet a;
    public float b;
    public float c;
    public boolean d;
    public final Lazy e;

    public final void setMaxRadius(float f2) {
    }

    public final void setMaxStrokeWidth(float f2) {
    }

    public final float getAlphaForAnim() {
        return this.c;
    }

    public final AnimatorSet getBreatheAnimator() {
        return this.a;
    }

    public final float getRadius() {
        return this.b;
    }

    private final Paint getCirclePaint() {
        return (Paint) this.e.getValue();
    }

    static {
        C04H6.LIZ(16.765d);
        C04H6.LIZ(5.8d);
        i = 0.9f;
    }

    public final void setAlphaForAnim(float f2) {
        this.c = f2;
    }

    public final void setBreatheAnimationEnable(boolean z) {
        this.d = z;
    }

    public final void setBreatheAnimator(AnimatorSet animatorSet) {
        this.a = animatorSet;
    }

    public final void setEnableBreatheAnimation(boolean z) {
        this.d = z;
    }

    public final void setRadius(float f2) {
        this.b = f2;
    }

    public final void setShadowRadius(float f2) {
        h = f2;
    }

    public final void setStrokeWidth(float f2) {
        g = f2;
    }

    public final void setViewRadius(float f2) {
        f = f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1113304Gy(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = f;
        this.c = i;
        this.d = true;
        setLayerType(1, null);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(904));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.ui.ent.ic.VisionSearchIconView", "com_ss_android_ugc_aweme_visionsearch_ui_entrance_icon_VisionSearchIconView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.d) {
            setAlpha(i);
            this.b = f;
        }
        getCirclePaint().setStrokeWidth((this.b / f) * g);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.b, getCirclePaint());
        if (this.d) {
            setAlpha(this.c);
        }
    }
}
