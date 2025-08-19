package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.closefriends.camera.viewmodel.MomentCameraStageViewModel;

/* renamed from: X.0w59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771160w59 {
    public static MomentCameraStageViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (MomentCameraStageViewModel) ViewModelProviders.of(fragmentActivity).get(MomentCameraStageViewModel.class);
    }
}
