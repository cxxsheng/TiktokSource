package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseSupplementaryFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1507905oY {
    public static void LIZ(FragmentManager fragmentManager, int i, Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        EnterpriseSupplementaryFragment enterpriseSupplementaryFragment = new EnterpriseSupplementaryFragment();
        enterpriseSupplementaryFragment.callback = callback;
        Bundle bundle = new Bundle();
        bundle.putInt("SCENE", i);
        bundle.putInt("MAX_IMAGE_COUNT", 5);
        bundle.putBoolean("SHOULD_FINISH_ACTIVITY", true);
        enterpriseSupplementaryFragment.setArguments(bundle);
        if (fragmentManager != null) {
            enterpriseSupplementaryFragment.show(fragmentManager, "EnterpriseSupplementaryFragment");
        }
    }
}
