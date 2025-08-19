package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchTagMobViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ZD4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZD4 {
    @JvmStatic
    public static SearchTagMobViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (SearchTagMobViewModel) ViewModelProviders.of(fragmentActivity).get(SearchTagMobViewModel.class);
        }
        return null;
    }
}
