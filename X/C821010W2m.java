package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.profile.presenter.ProfileFavoriteSwitchViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821010W2m {
    @JvmStatic
    public static ProfileFavoriteSwitchViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (ProfileFavoriteSwitchViewModel) ViewModelProviders.of(activity).get("ProfileFavoriteSwitchViewModel", ProfileFavoriteSwitchViewModel.class);
    }
}
