package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0XjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860960XjH {
    @JvmStatic
    public static SearchSwipeBackViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || !SearchBackGestureOptAB.LIZ(fragmentActivity)) {
            return null;
        }
        return (SearchSwipeBackViewModel) ViewModelProviders.of(fragmentActivity).get(SearchSwipeBackViewModel.class);
    }
}
