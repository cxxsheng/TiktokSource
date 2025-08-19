package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.viewmodel.CommonSubscribePanelViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FUQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FUQ {
    public Fragment LIZ;
    public FragmentActivity LIZIZ;
    public CommonSubscribePanelViewModel LIZJ;

    public final FragmentActivity LIZ() {
        FragmentActivity fragmentActivity = this.LIZIZ;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    public final Fragment LIZIZ() {
        Fragment fragment = this.LIZ;
        if (fragment != null) {
            return fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final CommonSubscribePanelViewModel LIZJ() {
        CommonSubscribePanelViewModel commonSubscribePanelViewModel = this.LIZJ;
        if (commonSubscribePanelViewModel != null) {
            return commonSubscribePanelViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }
}
