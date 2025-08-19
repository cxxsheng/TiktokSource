package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;

/* renamed from: X.0jsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301890jsG {
    public static C2OtherEntranceViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || !(!fragmentActivity.isDestroyed())) {
            return null;
        }
        return (C2OtherEntranceViewModel) ViewModelProviders.of(fragmentActivity).get(C2OtherEntranceViewModel.class);
    }
}
