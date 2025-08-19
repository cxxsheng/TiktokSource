package Y;

import X.C1725810uu0;
import X.InterfaceC1725780utx;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamDotSpanAppender;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AUListenerS227S0200000_34 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onAnimationUpdate$1(AUListenerS227S0200000_34 aUListenerS227S0200000_34, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) aUListenerS227S0200000_34.l0;
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = iIntValue;
        }
        ConstraintLayout constraintLayout = ((FormatTitleFollowUI) aUListenerS227S0200000_34.l1).followContainer;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followContainer");
            constraintLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, (ConstraintLayout.LayoutParams) aUListenerS227S0200000_34.l0);
    }

    public static final void onAnimationUpdate$0(AUListenerS227S0200000_34 aUListenerS227S0200000_34, ValueAnimator it) {
        Editable editable;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((StreamDotSpanAppender) aUListenerS227S0200000_34.l0).LIZ().LIZ(new C1725810uu0(Integer.valueOf((int) (((Float) animatedValue).floatValue() * 255)), 3));
        CharSequence text = ((InterfaceC1725780utx) aUListenerS227S0200000_34.l1).getText();
        if ((text instanceof Editable) && (editable = (Editable) text) != null) {
            int spanStart = editable.getSpanStart(((StreamDotSpanAppender) aUListenerS227S0200000_34.l0).LIZ());
            int spanEnd = editable.getSpanEnd(((StreamDotSpanAppender) aUListenerS227S0200000_34.l0).LIZ());
            int spanFlags = editable.getSpanFlags(((StreamDotSpanAppender) aUListenerS227S0200000_34.l0).LIZ());
            editable.removeSpan(((StreamDotSpanAppender) aUListenerS227S0200000_34.l0).LIZ());
            editable.setSpan(((StreamDotSpanAppender) aUListenerS227S0200000_34.l0).LIZ(), spanStart, spanEnd, spanFlags);
            ((InterfaceC1725780utx) aUListenerS227S0200000_34.l1).setText(editable);
        }
    }

    public AUListenerS227S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
