package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08SJ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08SJ {
    @JvmStatic
    public static ChallengeDetailViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (ChallengeDetailViewModel) ViewModelProviders.of(activity).get(ChallengeDetailViewModel.class);
    }
}
