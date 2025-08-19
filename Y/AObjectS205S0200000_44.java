package Y;

import X.AbstractC20719615vj;
import X.AbstractC20793016Ib;
import X.C0LMC;
import X.C18JD;
import X.C21607119aU;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.PadMultiScreenServiceImpl;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AObjectS205S0200000_44 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS205S0200000_44 aObjectS205S0200000_44, Object obj) {
        AbstractC20719615vj result = (AbstractC20719615vj) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) aObjectS205S0200000_44.l0);
        ((C18JD) aObjectS205S0200000_44.l1).LIZ(result);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS205S0200000_44 aObjectS205S0200000_44, Object obj) {
        C21607119aU c21607119aU = (C21607119aU) aObjectS205S0200000_44.l0;
        Fragment fragment = (Fragment) aObjectS205S0200000_44.l1;
        CallScope callScope = (CallScope) obj;
        c21607119aU.getClass();
        callScope.on(4, new ARunnableS175S0200000_44(c21607119aU, fragment, 28));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$3(AObjectS205S0200000_44 aObjectS205S0200000_44, Object obj) {
        C0LMC c0lmc = (C0LMC) aObjectS205S0200000_44.l0;
        AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) aObjectS205S0200000_44.l1;
        CallScope callScope = (CallScope) obj;
        c0lmc.getClass();
        callScope.on(3, new ARunnableS152S0200000_13(c0lmc, abstractC20793016Ib, 3));
        return callScope.onDefault(new ARunnableS380S0100000_44(abstractC20793016Ib, 98));
    }

    public static final Object invoke$0(AObjectS205S0200000_44 aObjectS205S0200000_44, Object obj) {
        ButtonAdBottomLabelView buttonAdBottomLabelView = (ButtonAdBottomLabelView) aObjectS205S0200000_44.l0;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aObjectS205S0200000_44.l1;
        int iMin = (int) Math.min((int) UIUtils.dip2Px(buttonAdBottomLabelView.getContext(), ((Integer) obj).intValue() - 100), UIUtils.dip2Px(buttonAdBottomLabelView.getContext(), 500.0f));
        if ((buttonAdBottomLabelView.getContext() instanceof FragmentActivity) && PadMultiScreenServiceImpl.LJJIJIL().isMultiSplitScreenOpen((FragmentActivity) buttonAdBottomLabelView.getContext())) {
            iMin = -1;
        }
        if (iMin != layoutParams.width) {
            layoutParams.width = iMin;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView.c, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = buttonAdBottomLabelView.getLayoutParams();
            layoutParams2.width = layoutParams.width;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView, layoutParams2);
            return null;
        }
        return null;
    }

    public AObjectS205S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
