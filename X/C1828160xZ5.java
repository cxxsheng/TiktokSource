package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xZ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828160xZ5 {
    public static XrRingToneMediatorViewModel LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (XrRingToneMediatorViewModel) ViewModelProviders.of(fragment).get(XrRingToneMediatorViewModel.class);
    }
}
