package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM;

/* renamed from: X.0LQQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LQQ {
    public static ChangeQRStyleFragmentVM LIZ(Fragment fragment) {
        if (fragment != null && fragment.getActivity() != null) {
            return (ChangeQRStyleFragmentVM) ViewModelProviders.of(fragment).get(ChangeQRStyleFragmentVM.class);
        }
        return null;
    }
}
