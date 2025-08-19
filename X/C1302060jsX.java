package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.InteractiveNoticeSharedAVM;

/* renamed from: X.0jsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302060jsX {
    public static InteractiveNoticeSharedAVM LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (InteractiveNoticeSharedAVM) ViewModelProviders.of(fragmentActivity).get(InteractiveNoticeSharedAVM.class);
        }
        return null;
    }
}
