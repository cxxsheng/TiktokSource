package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.notification.general.viewmodel.GeneralNotificationViewModel;

/* renamed from: X.05id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1471205id {
    public static GeneralNotificationViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (GeneralNotificationViewModel) ViewModelProviders.of(fragmentActivity).get(GeneralNotificationViewModel.class);
    }
}
