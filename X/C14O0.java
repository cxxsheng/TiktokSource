package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.notification.general.viewmodel.NoticeResponseViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14O0, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14O0 {
    public static NoticeResponseViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (NoticeResponseViewModel) ViewModelProviders.of(activity).get(NoticeResponseViewModel.class);
    }
}
