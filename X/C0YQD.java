package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;

/* renamed from: X.0YQD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQD {
    public static SearchImmersiveHelper LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (SearchImmersiveHelper) ViewModelProviders.of(fragmentActivity).get(SearchImmersiveHelper.class);
        }
        return null;
    }
}
