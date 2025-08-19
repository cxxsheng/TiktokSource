package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel;

/* renamed from: X.0w5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771170w5A {
    public static MomentPublishViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (MomentPublishViewModel) ViewModelProviders.of(fragmentActivity).get(MomentPublishViewModel.class);
        }
        return null;
    }
}
