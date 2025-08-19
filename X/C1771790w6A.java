package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;

/* renamed from: X.0w6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771790w6A {
    public static NowCameraStageViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (NowCameraStageViewModel) ViewModelProviders.of(fragmentActivity).get(NowCameraStageViewModel.class);
    }
}
