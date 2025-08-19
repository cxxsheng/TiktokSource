package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.RandomAnimViewModel;

/* renamed from: X.0w5Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771330w5Q {
    public static RandomAnimViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (RandomAnimViewModel) ViewModelProviders.of(fragmentActivity).get(RandomAnimViewModel.class);
        }
        return null;
    }
}
