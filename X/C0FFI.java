package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;

/* renamed from: X.0FFI, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FFI {
    public static MateListGuideVM LIZ(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return (MateListGuideVM) ViewModelProviders.of(fragment).get(MateListGuideVM.class);
        }
        return null;
    }
}
