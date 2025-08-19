package X;

import Y.AUListenerS202S0100000_17;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.animation.TranslateAnimation;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719410S3s {
    public final View LIZ;
    public final C0S1H LIZIZ;
    public final Function3<Float, Float, Float, Unit> LIZJ;
    public final Function1<Float, Unit> LIZLLL;
    public final Function4<Integer, Integer, Integer, Integer, Unit> LJ;
    public int LJFF;
    public float LJI;
    public final Activity LJII;
    public int LJIIIIZZ;

    public final void LIZ(int i, int i2) {
        float f = i;
        float f2 = i2;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, f, f2);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.LIZ.startAnimation(translateAnimation);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS202S0100000_17(this, 0));
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C719410S3s(View view, C0S1H mVEEditor, Function3<? super Float, ? super Float, ? super Float, Unit> scaleAnimLayouts, Function1<? super Float, Unit> scaleAnimLayoutsSimple, Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> scaleAnimFirstFrameView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mVEEditor, "mVEEditor");
        Intrinsics.checkNotNullParameter(scaleAnimLayouts, "scaleAnimLayouts");
        Intrinsics.checkNotNullParameter(scaleAnimLayoutsSimple, "scaleAnimLayoutsSimple");
        Intrinsics.checkNotNullParameter(scaleAnimFirstFrameView, "scaleAnimFirstFrameView");
        this.LIZ = view;
        this.LIZIZ = mVEEditor;
        this.LIZJ = scaleAnimLayouts;
        this.LIZLLL = scaleAnimLayoutsSimple;
        this.LJ = scaleAnimFirstFrameView;
        Context context = view.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.LJII = (Activity) context;
        this.LJIIIIZZ = UserPublishActiveness.INVALID_VALUE;
    }
}
