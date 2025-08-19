package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03VR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03VR {
    public static C2PreviewViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(!activity.isDestroyed())) {
            return null;
        }
        return (C2PreviewViewModel) ViewModelProviders.of(activity).get(C2PreviewViewModel.class);
    }
}
