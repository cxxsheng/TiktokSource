package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;

/* renamed from: X.092D, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092D {
    public static RelatedVideoViewModel LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            return (RelatedVideoViewModel) ViewModelProviders.of(fragmentActivity).get(RelatedVideoViewModel.class);
        }
        return new RelatedVideoViewModel();
    }

    public static RelatedVideoViewModel LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new RelatedVideoViewModel();
        }
        return (RelatedVideoViewModel) ViewModelProviders.of(fragmentActivity).get(RelatedVideoViewModel.class);
    }
}
