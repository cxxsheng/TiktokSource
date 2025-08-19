package Y;

import X.C1383460lzp;
import X.C2266508nc;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgMediaViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AUListenerS0S0112000_4 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public boolean z1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS0S0112000_4 aUListenerS0S0112000_4, ValueAnimator it) {
        float fFloatValue;
        float fFloatValue2;
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null && num.intValue() <= aUListenerS0S0112000_4.i2 && num.intValue() >= aUListenerS0S0112000_4.i3) {
            ViewGroup.LayoutParams layoutParams = ((OwnerMsgMediaViewHolder) aUListenerS0S0112000_4.l0).l2().getLayoutParams();
            layoutParams.height = num.intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((OwnerMsgMediaViewHolder) aUListenerS0S0112000_4.l0).l2(), layoutParams);
        }
        Float fValueOf = Float.valueOf(it.getAnimatedFraction());
        if (fValueOf != null && fValueOf.floatValue() >= 0.0f && fValueOf.floatValue() <= 1.0f) {
            RemoteImageView remoteImageViewL2 = ((OwnerMsgMediaViewHolder) aUListenerS0S0112000_4.l0).l2();
            if (aUListenerS0S0112000_4.z1) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 1.0f - fValueOf.floatValue();
            }
            remoteImageViewL2.setAlpha(fFloatValue);
            TextView textViewM2 = ((OwnerMsgMediaViewHolder) aUListenerS0S0112000_4.l0).m2();
            if (aUListenerS0S0112000_4.z1) {
                fFloatValue2 = 1.0f - fValueOf.floatValue();
            } else {
                fFloatValue2 = fValueOf.floatValue();
            }
            textViewM2.setAlpha(fFloatValue2);
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0112000_4 aUListenerS0S0112000_4, ValueAnimator it) {
        Integer num;
        int iIntValue;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((C2266508nc) aUListenerS0S0112000_4.l0).LIZ()) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Object objEvaluate = ((C2266508nc) aUListenerS0S0112000_4.l0).getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(aUListenerS0S0112000_4.i2), Integer.valueOf(aUListenerS0S0112000_4.i3));
        if (objEvaluate instanceof Integer) {
            num = (Integer) objEvaluate;
        } else {
            num = null;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        DrawableCompat.setTint(((C2266508nc) aUListenerS0S0112000_4.l0).a.getDrawable(), iIntValue);
        if (!aUListenerS0S0112000_4.z1) {
            ((C2266508nc) aUListenerS0S0112000_4.l0).a.setPivotX(r1.getWidth() / 2.0f);
            ((C2266508nc) aUListenerS0S0112000_4.l0).a.setPivotY(r1.getHeight() / 2.0f);
            ((C2266508nc) aUListenerS0S0112000_4.l0).a.setRotation((-5) * fFloatValue);
            float f = 1 + (0.1f * fFloatValue);
            ((C2266508nc) aUListenerS0S0112000_4.l0).a.setScaleX(f);
            ((C2266508nc) aUListenerS0S0112000_4.l0).a.setScaleY(f);
        }
        if (fFloatValue == 1.0f && !aUListenerS0S0112000_4.z1) {
            C2266508nc c2266508nc = (C2266508nc) aUListenerS0S0112000_4.l0;
            if (c2266508nc.LIZ()) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(c2266508nc, 126));
                c2266508nc.g = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            }
        }
    }

    public AUListenerS0S0112000_4(int i, int i2, Object obj, boolean z, int i3) {
        this.$t = i3;
        this.i2 = i;
        this.i3 = i2;
        this.l0 = obj;
        this.z1 = z;
    }
}
