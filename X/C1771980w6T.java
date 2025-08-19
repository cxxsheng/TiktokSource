package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;

/* renamed from: X.0w6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771980w6T {
    public static NowPublishViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (NowPublishViewModel) ViewModelProviders.of(fragmentActivity).get(NowPublishViewModel.class);
        }
        return null;
    }
}
