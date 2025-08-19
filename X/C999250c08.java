package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;

/* renamed from: X.0c08, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999250c08 {
    public static final Fragment LIZ(Fragment fragment) {
        if (fragment instanceof NearbyContainerFragment) {
            C1B2O c1b2o = ((NearbyContainerFragment) fragment).z;
            if (!(c1b2o instanceof Fragment)) {
                return null;
            }
            return c1b2o;
        }
        return fragment;
    }
}
