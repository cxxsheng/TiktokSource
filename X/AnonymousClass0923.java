package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.vm.LongVideoViewModel;

/* renamed from: X.0923, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0923 {
    public static LongVideoViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new LongVideoViewModel();
        }
        return (LongVideoViewModel) ViewModelProviders.of(fragmentActivity).get(LongVideoViewModel.class);
    }
}
