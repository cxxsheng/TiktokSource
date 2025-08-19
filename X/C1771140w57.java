package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentCameraRemoteSettings;
import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w57, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771140w57 {
    public static float LIZIZ() {
        if (MomentCameraRatio.One2One == MomentCameraRatio.Four2Three) {
            return 1.0f;
        }
        return MomentCameraRemoteSettings.LIZ().LIZIZ();
    }

    public static MomentShootViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (MomentShootViewModel) ViewModelProviders.of(activity).get(MomentShootViewModel.class);
    }
}
