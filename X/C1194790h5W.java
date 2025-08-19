package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchQRCodeViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0h5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194790h5W {
    @JvmStatic
    public static VisualSearchViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        VisualSearchViewModel visualSearchViewModel = (VisualSearchViewModel) ViewModelProviders.of(fragmentActivity).get(VisualSearchViewModel.class);
        visualSearchViewModel.b = (VisualSearchQRCodeViewModel) ViewModelProviders.of(fragmentActivity).get(VisualSearchQRCodeViewModel.class);
        return visualSearchViewModel;
    }
}
