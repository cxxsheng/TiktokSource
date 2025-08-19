package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchDataDiffViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gTS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171190gTS {
    @JvmStatic
    public static SearchDataDiffViewModel LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (SearchDataDiffViewModel) ViewModelProviders.of(fragment).get(SearchDataDiffViewModel.class);
        }
        return null;
    }
}
