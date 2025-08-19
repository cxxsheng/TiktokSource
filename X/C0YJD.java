package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YJD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YJD {
    @JvmStatic
    public static ECSearchViewModel LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (ECSearchViewModel) ViewModelProviders.of(fragment).get(ECSearchViewModel.class);
        }
        return null;
    }
}
