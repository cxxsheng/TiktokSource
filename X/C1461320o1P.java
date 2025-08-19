package X;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.SingleAnimTask;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.Type;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o1P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461320o1P {
    public final Context LIZ;
    public final AbstractC1456330ntM LIZIZ;
    public final ViewGroup LIZJ;
    public final ViewGravity LIZLLL;
    public final int LJ;
    public final C1459130nxs LJFF;
    public final Function1<View, Unit> LJI;
    public BaseMessageView LJII;

    public final SingleAnimTask LIZIZ() {
        ValueAnimator valueAnimatorOfFloat;
        BaseMessageView baseMessageView = this.LJII;
        if (baseMessageView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(baseMessageView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(Math.max(100L, this.LJFF.LIZJ));
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            valueAnimatorOfFloat = objectAnimatorOfFloat;
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
        }
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        SingleAnimTask singleAnimTask = new SingleAnimTask(valueAnimatorOfFloat, Type.OUT);
        singleAnimTask.LIZ(new C1461400o1X(AFLambdaS328S0000000_30.get$arr$(110), new ALambdaS861S0100000_30(this, 34)));
        return singleAnimTask;
    }

    public final SingleAnimTask LIZ() {
        ValueAnimator valueAnimatorOfFloat;
        this.LJII = C08US.LIZ(this.LIZ, this.LIZIZ, this.LJ);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, this.LIZLLL.getV());
        BaseMessageView baseMessageView = this.LJII;
        if (baseMessageView instanceof BaseMessageView) {
            Intrinsics.checkNotNull(baseMessageView, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView");
            layoutParams.topMargin = baseMessageView.getTopMargin();
        }
        BaseMessageView baseMessageView2 = this.LJII;
        if (baseMessageView2 != null) {
            baseMessageView2.setVisibility(8);
            this.LIZJ.addView(baseMessageView2, layoutParams);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(baseMessageView2, "translationY", -100.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(Math.max(100L, this.LJFF.LIZIZ));
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            valueAnimatorOfFloat = objectAnimatorOfFloat;
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
        }
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        SingleAnimTask singleAnimTask = new SingleAnimTask(valueAnimatorOfFloat, Type.IN);
        singleAnimTask.LIZ(new C1461400o1X(new ALambdaS861S0100000_30(this, 33), AFLambdaS328S0000000_30.get$arr$(109)));
        return singleAnimTask;
    }

    public static SingleAnimTask LIZJ(long j, Type type) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return new SingleAnimTask(valueAnimatorOfFloat, type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1461320o1P(Context context, AbstractC1456330ntM message, ViewGroup container, ViewGravity gravity, int i, C1459130nxs animaDuration, Function1<? super View, Unit> checkSafeBorder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(animaDuration, "animaDuration");
        Intrinsics.checkNotNullParameter(checkSafeBorder, "checkSafeBorder");
        this.LIZ = context;
        this.LIZIZ = message;
        this.LIZJ = container;
        this.LIZLLL = gravity;
        this.LJ = i;
        this.LJFF = animaDuration;
        this.LJI = checkSafeBorder;
    }
}
