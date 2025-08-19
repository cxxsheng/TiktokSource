package Y;

import X.C085A;
import X.C207702169h;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgTextViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS3S0102000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS3S0102000_4 aUListenerS3S0102000_4, ValueAnimator it) {
        Integer num;
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            OwnerMsgTextViewHolder ownerMsgTextViewHolder = (OwnerMsgTextViewHolder) aUListenerS3S0102000_4.l0;
            if (aUListenerS3S0102000_4.i1 < aUListenerS3S0102000_4.i2) {
                z = true;
            } else {
                z = false;
            }
            ownerMsgTextViewHolder.i2(num.intValue(), z);
            ViewGroup.LayoutParams layoutParams = ((OwnerMsgTextViewHolder) aUListenerS3S0102000_4.l0).j2().getLayoutParams();
            layoutParams.height = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((OwnerMsgTextViewHolder) aUListenerS3S0102000_4.l0).j2(), layoutParams);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS3S0102000_4 aUListenerS3S0102000_4, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((C207702169h) aUListenerS3S0102000_4.l0).i.getLayoutParams().height = (int) (C085A.LIZJ(14) * fFloatValue);
        ViewGroup.LayoutParams layoutParams = ((C207702169h) aUListenerS3S0102000_4.l0).f4251m.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) (aUListenerS3S0102000_4.i1 + (fFloatValue * aUListenerS3S0102000_4.i2));
        }
        ((C207702169h) aUListenerS3S0102000_4.l0).f4251m.requestLayout();
        ((C207702169h) aUListenerS3S0102000_4.l0).i.requestLayout();
    }

    public static final void onAnimationUpdate$2(AUListenerS3S0102000_4 aUListenerS3S0102000_4, ValueAnimator it) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup.LayoutParams layoutParams = ((C207702169h) aUListenerS3S0102000_4.l0).f4251m.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = aUListenerS3S0102000_4.i1 + ((int) (aUListenerS3S0102000_4.i2 * fFloatValue));
        }
        ((C207702169h) aUListenerS3S0102000_4.l0).j.setAlpha(fFloatValue);
        ViewGroup.LayoutParams layoutParams2 = ((C207702169h) aUListenerS3S0102000_4.l0).j.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            int i = C207702169h.f4250t;
            marginLayoutParams.topMargin = (int) (C207702169h.u * (1 - fFloatValue));
        }
        ((C207702169h) aUListenerS3S0102000_4.l0).f4251m.requestLayout();
    }

    public AUListenerS3S0102000_4(Object obj, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }
}
