package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.face2face.viewmodel.F2fFollowWaitViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782010UfE {
    public static F2fFollowWaitViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (F2fFollowWaitViewModel) ViewModelProviders.of(activity).get(F2fFollowWaitViewModel.class);
    }
}
