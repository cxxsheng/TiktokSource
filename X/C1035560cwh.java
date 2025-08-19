package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0cwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035560cwh {
    @JvmStatic
    public static VisualSearchHistoryViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (VisualSearchHistoryViewModel) ViewModelProviders.of(fragmentActivity).get(VisualSearchHistoryViewModel.class);
    }
}
