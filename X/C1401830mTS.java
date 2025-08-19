package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.closefriends.digg.MomentDiggLottieViewModel;

/* renamed from: X.0mTS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401830mTS {
    public static MomentDiggLottieViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (MomentDiggLottieViewModel) ViewModelProviders.of(fragmentActivity).get(MomentDiggLottieViewModel.class);
    }
}
