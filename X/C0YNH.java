package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YNH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNH {
    @JvmStatic
    public static ECTabFeedManager LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (ECTabFeedManager) ViewModelProviders.of(fragment).get(ECTabFeedManager.class);
        }
        return null;
    }
}
