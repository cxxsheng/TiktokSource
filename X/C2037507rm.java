package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.vm.PageControlViewModel;

/* renamed from: X.07rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2037507rm {
    public static PageControlViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new PageControlViewModel();
        }
        return (PageControlViewModel) ViewModelProviders.of(fragmentActivity).get(PageControlViewModel.class);
    }
}
