package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.lang.ref.WeakReference;

/* renamed from: X.0UoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787790UoY {
    public static C778160UXr LIZ() {
        Activity activity;
        FragmentActivity fragmentActivity;
        WeakReference<Activity> weakReferenceQ;
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (weakReferenceQ = iSearchServiceLIZIZ.Q()) != null) {
            activity = weakReferenceQ.get();
        } else {
            activity = null;
        }
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        return (C778160UXr) ViewModelProviders.of(fragmentActivity).get(C778160UXr.class);
    }
}
