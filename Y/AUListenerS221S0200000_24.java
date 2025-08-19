package Y;

import X.InterfaceC1759270vly;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter.FeedActivityButtonResourcePresenter;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchHistoryCardNormalViewHolder;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class AUListenerS221S0200000_24 implements ValueAnimator.AnimatorUpdateListener {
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS221S0200000_24 aUListenerS221S0200000_24, ValueAnimator it) {
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            ((View) aUListenerS221S0200000_24.l0).setAlpha(((Float) animatedValue).floatValue());
            InterfaceC1759270vly interfaceC1759270vly = (InterfaceC1759270vly) aUListenerS221S0200000_24.l1;
            if (interfaceC1759270vly != null) {
                interfaceC1759270vly.LIZJ();
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
    }

    public static final void onAnimationUpdate$1(AUListenerS221S0200000_24 aUListenerS221S0200000_24, ValueAnimator it) {
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if (animatedValue != null) {
            ((View) aUListenerS221S0200000_24.l0).getLayoutParams().height = ((Integer) animatedValue).intValue();
            ((View) aUListenerS221S0200000_24.l0).requestLayout();
            InterfaceC1759270vly interfaceC1759270vly = (InterfaceC1759270vly) aUListenerS221S0200000_24.l1;
            if (interfaceC1759270vly != null) {
                interfaceC1759270vly.LIZJ();
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
    }

    public static final void onAnimationUpdate$2(AUListenerS221S0200000_24 aUListenerS221S0200000_24, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedActivityButtonResourcePresenter feedActivityButtonResourcePresenter = (FeedActivityButtonResourcePresenter) aUListenerS221S0200000_24.l0;
        View view = (View) aUListenerS221S0200000_24.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        feedActivityButtonResourcePresenter.getClass();
        FeedActivityButtonResourcePresenter.LJJLI(iIntValue, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onAnimationUpdate$3(AUListenerS221S0200000_24 aUListenerS221S0200000_24, ValueAnimator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Object animatedValue = p0.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        T t2 = ((Ref.ObjectRef) aUListenerS221S0200000_24.l0).element;
        ((ViewGroup.LayoutParams) t2).height = iIntValue;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((VisualSearchHistoryCardNormalViewHolder) aUListenerS221S0200000_24.l1).a, (ViewGroup.LayoutParams) t2);
        ((VisualSearchHistoryCardNormalViewHolder) aUListenerS221S0200000_24.l1).a.requestLayout();
    }

    public AUListenerS221S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
