package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.visualsearch.VisualImageGuideTracker;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162720gFn {
    public static VisualSearchImageGuideHelper LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((C1162730gFo) ViewModelProviders.of(activity).get(C1162730gFo.class)).a;
    }

    @JvmStatic
    public static VisualImageGuideTracker LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return ((C1162730gFo) ViewModelProviders.of(fragmentActivity).get(C1162730gFo.class)).b;
    }
}
