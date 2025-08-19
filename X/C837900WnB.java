package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0WnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837900WnB {
    @JvmStatic
    public static VisualSearchResultViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (VisualSearchResultViewModel) ViewModelProviders.of(fragmentActivity).get(VisualSearchResultViewModel.class);
    }
}
