package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890840YqN {
    @JvmStatic
    public static SearchFluencyMonitor LIZ(Fragment fragment) {
        if (fragment == null || fragment.isDetached() || fragment.getActivity() == null) {
            return null;
        }
        return (SearchFluencyMonitor) ViewModelProviders.of(fragment).get(SearchFluencyMonitor.class);
    }
}
