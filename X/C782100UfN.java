package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782100UfN {
    public static FollowFeedRequestViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (FollowFeedRequestViewModel) ViewModelProviders.of(activity).get(FollowFeedRequestViewModel.class);
    }
}
