package X;

import Y.AUListenerS169S0300000_29;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0lSE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362630lSE {
    public final Context LIZ;
    public C2194581Ao1 LIZIZ;
    public InterfaceC2193541AmL LIZJ;
    public View LIZLLL;
    public C1362470lRy LJ;
    public final C1362620lSD LJFF;
    public AbstractC1363220lTB LJI;
    public C1362570lS8 LJII;
    public FrameLayout.LayoutParams LJIIIIZZ;
    public final ValueAnimator LJIIIZ;

    public C1362630lSE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LJ = new C1362470lRy();
        this.LJFF = new C1362620lSD();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        this.LJIIIZ = valueAnimatorOfInt;
    }

    public final void LIZ(AbstractC1363220lTB abstractC1363220lTB, AbstractC1363220lTB abstractC1363220lTB2) {
        if (this.LJIIIZ.isRunning()) {
            this.LJIIIZ.cancel();
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        this.LJIIIZ.setDuration(350L);
        this.LJIIIZ.setInterpolator(new InterpolatorC836940Wld(21));
        this.LJIIIZ.removeAllUpdateListeners();
        this.LJIIIZ.addUpdateListener(new AUListenerS169S0300000_29(floatRef, abstractC1363220lTB, abstractC1363220lTB2, 1));
        if (abstractC1363220lTB != null) {
            abstractC1363220lTB.LJIIIIZZ();
        }
        if (abstractC1363220lTB2 != null) {
            abstractC1363220lTB2.f = false;
            abstractC1363220lTB2.g = -1;
            abstractC1363220lTB2.h = -1;
            abstractC1363220lTB2.i = null;
            abstractC1363220lTB2.LJII();
            abstractC1363220lTB2.LJFF();
        }
        this.LJIIIZ.start();
    }
}
