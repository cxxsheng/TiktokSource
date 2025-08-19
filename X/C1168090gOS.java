package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gOS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168090gOS {
    public static void LJFF(View anchorView, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static int LIZLLL() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static Set LIZJ() {
        Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf("SearchIntermediateSuggestDataAbility", "SearchIntermediateLynxEventAbility", "SearchIntermediateComponentLoadedAbility", "SearchIntermediateCommonAbility");
        if (SearchInputBarAiConfig.LIZ().getEnable() && SearchInputBarAiConfig.LIZ().getEnablePageHeightAbility()) {
            setMutableSetOf.add("SearchIntermediatePageHeightAbility");
        }
        return setMutableSetOf;
    }

    public static C1186290gro LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1186290gro(context, i, false);
    }

    public static Drawable LIZIZ(InterfaceC1168100gOT interfaceC1168100gOT, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        interfaceC1168100gOT.LJIJJ();
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0840c0);
    }

    public static void LJ(DmtTabLayout dmtTabLayout, ViewGroup viewGroup) {
        if (dmtTabLayout != null && C860140Xhx.LIZ()) {
            dmtTabLayout.setSelectedTabIndicatorRadius(C1175810gau.P0);
            dmtTabLayout.setSelectedTabIndicatorWidth(C1175810gau.V0);
            ViewGroup.LayoutParams layoutParams = dmtTabLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = C1175810gau.b1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTabLayout, layoutParams);
            }
            dmtTabLayout.setSelectedTabIndicatorHeight((int) UIUtils.dip2Px(dmtTabLayout.getContext(), 3.0f));
            dmtTabLayout.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTabLayout.getContext(), R.color.TextSecondary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTabLayout.getContext(), R.color.TextPrimary));
            if (viewGroup != null) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = C1175810gau.b1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
            }
        }
    }
}
