package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PointF;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128110fLy extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C1128120fLz a;
    public final /* synthetic */ InterfaceC1128640fMp b;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        C1128120fLz c1128120fLz = this.a;
        float fFloatValue = C1127600fL9.LIZLLL.LJII().getSecond().floatValue();
        FloatViewLayout floatViewLayout = c1128120fLz.LIZIZ;
        Pair<Float, Float> pairLJIJ = floatViewLayout.LJIJ(new Pair<>(Float.valueOf(floatViewLayout.getX()), Float.valueOf(fFloatValue)));
        c1128120fLz.LIZIZ.setX(pairLJIJ.getFirst().floatValue());
        c1128120fLz.LIZIZ.setY(pairLJIJ.getSecond().floatValue());
        c1128120fLz.LIZJ.invoke(new PointF(pairLJIJ.getFirst().floatValue(), pairLJIJ.getSecond().floatValue()));
        this.b.LLJJJJJIL(true, true, true, true, false, true, null);
    }

    public C1128110fLy(C1128120fLz c1128120fLz, InterfaceC1128640fMp interfaceC1128640fMp) {
        this.a = c1128120fLz;
        this.b = interfaceC1128640fMp;
    }
}
