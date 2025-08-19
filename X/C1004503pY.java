package X;

import Y.AUListenerS208S0200000_1;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.c2recommend.view.C2SelectBtnLinearLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1004503pY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view, boolean z) {
        C2SelectBtnLinearLayout c2SelectBtnLinearLayout;
        if ((view instanceof C2SelectBtnLinearLayout) && (c2SelectBtnLinearLayout = (C2SelectBtnLinearLayout) view) != null) {
            c2SelectBtnLinearLayout.setForegroundAlpha(255);
            if (z) {
                ViewExtensionsKt.LJIIIIZZ(c2SelectBtnLinearLayout);
            }
            c2SelectBtnLinearLayout.animate().cancel();
            c2SelectBtnLinearLayout.setPivotX(c2SelectBtnLinearLayout.getWidth() / 2.0f);
            c2SelectBtnLinearLayout.setPivotY(c2SelectBtnLinearLayout.getHeight() / 2.0f);
            c2SelectBtnLinearLayout.setScaleX(0.0f);
            c2SelectBtnLinearLayout.setScaleY(0.0f);
            c2SelectBtnLinearLayout.setAlpha(1.0f);
        }
    }

    public static void LIZ(View view, Function0 action) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setPivotX(view.getWidth() / 2.0f);
        view.setPivotY(view.getHeight() / 2.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(50L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.33f, 1.0f, 0.68f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(view, action, 18));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(50L);
        valueAnimatorOfFloat2.setInterpolator(new InterpolatorC300840Bjz(0.33f, 1.0f, 0.68f, 1.0f));
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0200000_1(view, valueAnimatorOfFloat, 17));
        valueAnimatorOfFloat2.start();
    }
}
