package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZJ8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJ8 {
    public final SearchNewGoldTaskViewModel LIZ;

    public C0ZJ8(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = (SearchNewGoldTaskViewModel) new ViewModelProvider(activity).get(SearchNewGoldTaskViewModel.class);
    }
}
