package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2045007sz {
    @JvmStatic
    public static ECSearchSugViewModel LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (ECSearchSugViewModel) ViewModelProviders.of(fragment).get(ECSearchSugViewModel.class);
        }
        return null;
    }
}
