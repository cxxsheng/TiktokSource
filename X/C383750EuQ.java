package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel;

/* renamed from: X.0EuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383750EuQ {
    public static KiwiFruitViewModel LIZ(Fragment fragment) {
        if (fragment != null && fragment.getActivity() != null) {
            return (KiwiFruitViewModel) ViewModelProviders.of(fragment).get(C383720EuN.class);
        }
        return new C383720EuN();
    }
}
