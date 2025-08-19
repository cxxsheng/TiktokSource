package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0glv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182640glv {
    @JvmStatic
    public static FilterSelectStatusViewModel LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (FilterSelectStatusViewModel) ViewModelProviders.of(fragment).get(FilterSelectStatusViewModel.class);
        }
        return null;
    }
}
