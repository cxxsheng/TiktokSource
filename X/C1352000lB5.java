package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lB5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352000lB5 {
    public static NowShootViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (NowShootViewModel) ViewModelProviders.of(activity).get(NowShootViewModel.class);
    }
}
