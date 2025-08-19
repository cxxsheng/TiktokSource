package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;

/* renamed from: X.0ZJ7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJ7 {
    public static SelectStatusViewModel LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (SelectStatusViewModel) ViewModelProviders.of(fragmentActivity).get(SelectStatusViewModel.class);
    }
}
