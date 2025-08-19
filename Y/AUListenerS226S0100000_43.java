package Y;

import X.C1478970oTs;
import X.C17OU;
import X.C21100817b1;
import X.C21210417sh;
import X.C21210517si;
import X.C21211117so;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceSettingDialog;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.TipMVIView;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkRandomMatchDialogV2;
import com.bytedance.android.livesdk.chatroom.end.vip.VipLiveEndService;
import com.bytedance.android.livesdk.chatroom.end.vip.view.CountDownProgressView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AUListenerS226S0100000_43 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    public static final void onAnimationUpdate$8(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator valueAnimator) {
        PkRandomMatchDialogV2.updateHeightAnim$lambda$19((PkRandomMatchDialogV2) aUListenerS226S0100000_43.l0, valueAnimator);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
        }
    }

    public AUListenerS226S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator animator2) {
        Intrinsics.checkNotNullParameter(animator2, "animator2");
        ConstraintLayout constraintLayout = ((AnnounceChooseDialog) aUListenerS226S0100000_43.l0).announceChooseContainer;
        if (constraintLayout != null) {
            Object animatedValue = animator2.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            constraintLayout.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$7(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator va) {
        Integer num;
        Intrinsics.checkNotNullParameter(va, "va");
        Object animatedValue = va.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            C21100817b1.LIZ((View) aUListenerS226S0100000_43.l0, num.intValue());
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator animator2) {
        Intrinsics.checkNotNullParameter(animator2, "animator2");
        View view_$_findCachedViewById = ((AnnounceSettingDialog) aUListenerS226S0100000_43.l0)._$_findCachedViewById(R.id.az1);
        if (view_$_findCachedViewById != null) {
            Object animatedValue = animator2.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view_$_findCachedViewById.setAlpha(((Float) animatedValue).floatValue());
        }
    }

    public static final void onAnimationUpdate$2(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroupLJIILL = ((TipMVIView) aUListenerS226S0100000_43.l0).LJIILL();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        LayoutParamExtensionsKt.LJIILL(viewGroupLJIILL, (int) ((Float) animatedValue).floatValue());
        ((TipMVIView) aUListenerS226S0100000_43.l0).LJIILL().requestLayout();
    }

    public static final void onAnimationUpdate$3(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroupLJIILL = ((TipMVIView) aUListenerS226S0100000_43.l0).LJIILL();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        LayoutParamExtensionsKt.LJIILL(viewGroupLJIILL, (int) ((Float) animatedValue).floatValue());
        ((TipMVIView) aUListenerS226S0100000_43.l0).LJIILL().requestLayout();
    }

    public static final void onAnimationUpdate$5(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        Object animatedValue = anim.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C17OU) aUListenerS226S0100000_43.l0).LIZIZ.setGuidelinePercent(fFloatValue);
        ((C17OU) aUListenerS226S0100000_43.l0).LJIJ = fFloatValue;
    }

    public static final void onAnimationUpdate$6(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        CountDownProgressView countDownProgressView = ((VipLiveEndService) aUListenerS226S0100000_43.l0).LJ;
        if (countDownProgressView != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            countDownProgressView.h = ((Float) animatedValue).floatValue();
            countDownProgressView.invalidate();
        }
    }

    public static final void onAnimationUpdate$4(AUListenerS226S0100000_43 aUListenerS226S0100000_43, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C21211117so c21211117so = (C21211117so) aUListenerS226S0100000_43.l0;
        C1478970oTs c1478970oTsLIZIZ = C21210417sh.LIZIZ(c21211117so.c, c21211117so.b);
        C21211117so c21211117so2 = (C21211117so) aUListenerS226S0100000_43.l0;
        View view = c21211117so2.a;
        C1478970oTs c1478970oTs = c21211117so2.b;
        float animatedFraction = c21211117so2.getAnimatedFraction();
        Intrinsics.checkNotNullParameter(c1478970oTsLIZIZ, "<this>");
        C21210517si.LJ(view, C21210417sh.LJ(c1478970oTs, new C1478970oTs(c1478970oTsLIZIZ.LIZIZ().floatValue() * animatedFraction, c1478970oTsLIZIZ.LIZJ().floatValue() * animatedFraction)));
    }
}
