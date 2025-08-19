package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchDialogFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchNestedLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217880hgl {
    public static void LIZIZ(FragmentActivity fragmentActivity) {
        SearchNestedLayout searchNestedLayout;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            SearchDialogFragment searchDialogFragment = (SearchDialogFragment) supportFragmentManager.findFragmentByTag("com.ss.android.ugc.aweme.discover.ui.SearchDialogFragment");
            if (searchDialogFragment != null && (searchNestedLayout = searchDialogFragment.c) != null) {
                searchNestedLayout.LIZ(false, true);
            }
        }
    }

    public static void LIZJ(AmeBaseFragment ameBaseFragment, FragmentActivity fragmentActivity, String str, Function0 heightCalculator) {
        Intrinsics.checkNotNullParameter(heightCalculator, "heightCalculator");
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            try {
                LIZ(ameBaseFragment, fragmentActivity, str, heightCalculator);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea450", "sseadi", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("SearchDialogFragment", "", e);
            }
        }
    }

    public static SearchDialogFragment LIZ(AmeBaseFragment ameBaseFragment, FragmentActivity fragmentActivity, String str, Function0 function0) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        SearchDialogFragment searchDialogFragment = (SearchDialogFragment) supportFragmentManager.findFragmentByTag("com.ss.android.ugc.aweme.discover.ui.SearchDialogFragment");
        if (searchDialogFragment == null) {
            SearchDialogFragment searchDialogFragment2 = new SearchDialogFragment();
            searchDialogFragment2.l = str;
            searchDialogFragment2.k = ameBaseFragment;
            searchDialogFragment2.f9485m = function0;
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.j23, searchDialogFragment2, "com.ss.android.ugc.aweme.discover.ui.SearchDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return searchDialogFragment2;
        }
        searchDialogFragment.l = str;
        searchDialogFragment.k = ameBaseFragment;
        searchDialogFragment.f9485m = function0;
        searchDialogFragment.vV();
        FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction2.show(searchDialogFragment);
        fragmentTransactionBeginTransaction2.commit();
        searchDialogFragment.show();
        return searchDialogFragment;
    }
}
