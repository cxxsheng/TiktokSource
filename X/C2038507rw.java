package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.common.tab.ECSearchTabViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2038507rw {
    @JvmStatic
    public static ECSearchTabViewModel LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (ECSearchTabViewModel) ViewModelProviders.of(fragment).get(ECSearchTabViewModel.class);
        }
        return null;
    }
}
