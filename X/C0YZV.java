package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchRecyclerViewModel;

/* renamed from: X.0YZV, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZV {
    public static SearchRecyclerViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (SearchRecyclerViewModel) ViewModelProviders.of(fragmentActivity).get(SearchRecyclerViewModel.class);
    }
}
