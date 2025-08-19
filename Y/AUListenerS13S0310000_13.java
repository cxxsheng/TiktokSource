package Y;

import X.C0O3A;
import X.C1722340uoP;
import X.C1723450uqC;
import X.C1865790yXm;
import X.C579310Mh4;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class AUListenerS13S0310000_13 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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

    public static final void onAnimationUpdate$0(AUListenerS13S0310000_13 aUListenerS13S0310000_13, ValueAnimator animation) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iArgb;
        GradientDrawable gradientDrawable;
        Drawable drawableNewDrawable;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        if (aUListenerS13S0310000_13.z3) {
            C1722340uoP c1722340uoP = (C1722340uoP) aUListenerS13S0310000_13.l0;
            if (c1722340uoP != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = c1722340uoP.LIZLLL;
                iArgb = Color.argb(iIntValue, 105, 69, 178);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((TextOnlyCellUI) aUListenerS13S0310000_13.l1).getItemView().getContext(), R.color.__res_0x7f061007);
                iArgb = Color.argb(iIntValue, 4, 73, 141);
            }
        } else if (!C1865790yXm.LJIILJJIL()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((TextOnlyCellUI) aUListenerS13S0310000_13.l1).getItemView().getContext(), R.color.__res_0x7f061006);
            iArgb = Color.argb(iIntValue, 207, 207, 209);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((TextOnlyCellUI) aUListenerS13S0310000_13.l1).getItemView().getContext(), R.color.__res_0x7f061006);
            iArgb = Color.argb(iIntValue, 80, 81, 89);
        }
        if (C579310Mh4.LIZIZ == null) {
            C579310Mh4.LIZIZ = new C0O3A();
        }
        C579310Mh4.LIZIZ.getClass();
        int iLIZ = C0O3A.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iArgb);
        C1722340uoP c1722340uoP2 = (C1722340uoP) aUListenerS13S0310000_13.l0;
        if (c1722340uoP2 != null) {
            Drawable.ConstantState constantState = c1722340uoP2.getConstantState();
            Drawable drawableMutate = null;
            if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
                drawableMutate = drawableNewDrawable.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                TextOnlyCellUI textOnlyCellUI = (TextOnlyCellUI) aUListenerS13S0310000_13.l1;
                TextOnlyState textOnlyState = (TextOnlyState) aUListenerS13S0310000_13.l2;
                gradientDrawable.setColor(iLIZ);
                textOnlyCellUI.setBackground(textOnlyState, gradientDrawable);
            }
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS13S0310000_13 aUListenerS13S0310000_13, ValueAnimator animation) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iArgb;
        GradientDrawable gradientDrawable;
        Drawable drawableNewDrawable;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        GradientDrawable background = ((TextOnlyCellUI) aUListenerS13S0310000_13.l0).getBackground((TextOnlyState) aUListenerS13S0310000_13.l1);
        Drawable drawableMutate = null;
        if (!(background instanceof GradientDrawable)) {
            background = null;
        }
        if (aUListenerS13S0310000_13.z3) {
            if (ConversationExtKt.LJLZ(C1723450uqC.LIZ().LJII(((Message) aUListenerS13S0310000_13.l2).getConversationId()))) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9662FF");
                iArgb = Color.argb(iIntValue, 105, 69, 178);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((TextOnlyCellUI) aUListenerS13S0310000_13.l0).getItemView().getContext(), R.color.__res_0x7f061007);
                iArgb = Color.argb(iIntValue, 4, 73, 141);
            }
        } else if (!C1865790yXm.LJIILJJIL()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((TextOnlyCellUI) aUListenerS13S0310000_13.l0).getItemView().getContext(), R.color.__res_0x7f061006);
            iArgb = Color.argb(iIntValue, 207, 207, 209);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((TextOnlyCellUI) aUListenerS13S0310000_13.l0).getItemView().getContext(), R.color.__res_0x7f061006);
            iArgb = Color.argb(iIntValue, 80, 81, 89);
        }
        if (C579310Mh4.LIZIZ == null) {
            C579310Mh4.LIZIZ = new C0O3A();
        }
        C579310Mh4.LIZIZ.getClass();
        int iLIZ = C0O3A.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iArgb);
        if (background != null) {
            Drawable.ConstantState constantState = background.getConstantState();
            if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
                drawableMutate = drawableNewDrawable.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                TextOnlyCellUI textOnlyCellUI = (TextOnlyCellUI) aUListenerS13S0310000_13.l0;
                TextOnlyState textOnlyState = (TextOnlyState) aUListenerS13S0310000_13.l1;
                gradientDrawable.setColor(iLIZ);
                textOnlyCellUI.setBackground(textOnlyState, gradientDrawable);
            }
        }
    }

    public AUListenerS13S0310000_13(Object obj, Object obj2, boolean z, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z3 = z;
        this.l2 = obj3;
    }
}
