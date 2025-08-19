package X;

import android.widget.TabWidget;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303650jv6 {
    public FragmentTabHost LIZ;
    public C1303610jv2 LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(TeenAmeBaseFragment fragment) {
        C1303610jv2 c1303610jv2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentTabHost fragmentTabHost = this.LIZ;
        if (fragmentTabHost == null) {
            return;
        }
        fragmentTabHost.setup(fragment.getActivity(), fragment.getChildFragmentManager(), R.id.ztr);
        TabWidget tabWidget = fragmentTabHost.getTabWidget();
        if (tabWidget != null) {
            tabWidget.setVisibility(8);
        }
        if (fragment instanceof FragmentTabHost.OnTabSwitchListener) {
            fragmentTabHost.setOnTabSwitchListener((FragmentTabHost.OnTabSwitchListener) fragment);
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        C1303610jv2 c1303610jv2LIZ = C1300200jpX.LIZ(activity);
        this.LIZIZ = c1303610jv2LIZ;
        if (c1303610jv2LIZ != null) {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            c1303610jv2LIZ.a = fragmentTabHost;
            c1303610jv2LIZ.e = childFragmentManager;
        }
        FragmentActivity activity2 = fragment.getActivity();
        if (activity2 != null) {
            ScrollSwitchViewModel scrollSwitchViewModel = ScrollSwitchViewModel.Companion.get(activity2);
            C1303610jv2 c1303610jv22 = this.LIZIZ;
            if (c1303610jv22 != null) {
                c1303610jv22.g = new ALambdaS912S0100000_28(scrollSwitchViewModel, 493);
            }
        }
        if ((fragment instanceof InterfaceC1303640jv5) && (c1303610jv2 = this.LIZIZ) != null) {
            c1303610jv2.Yk1((InterfaceC1303640jv5) fragment);
        }
        C1303610jv2 c1303610jv23 = this.LIZIZ;
        if (c1303610jv23 != null) {
            c1303610jv23.Of(null, "TEEN_TAB_HOME", TeenHomePageFragment.class);
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(c1303610jv23, 833), AFLambdaS326S0000000_28.get$arr$(600));
        }
    }
}
