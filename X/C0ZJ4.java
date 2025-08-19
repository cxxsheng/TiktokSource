package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;

/* renamed from: X.0ZJ4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJ4 {
    public final Integer LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return ((SuggestViewModel) ViewModelProviders.of(fragmentActivity).get(SuggestViewModel.class)).bl1().getValue();
    }
}
