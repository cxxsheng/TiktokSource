package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07x4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2070307x4 {
    @JvmStatic
    public static ECSearchRequestViewModel LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (ECSearchRequestViewModel) ViewModelProviders.of(fragment).get(ECSearchRequestViewModel.class);
        }
        return null;
    }
}
