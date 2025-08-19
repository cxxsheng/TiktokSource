package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0bP7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976300bP7 {
    @JvmStatic
    public static NearbyC2PartlyRefreshViewModel LIZ(Fragment fragment) {
        if (fragment != null && fragment.getActivity() != null) {
            return (NearbyC2PartlyRefreshViewModel) ViewModelProviders.of(fragment).get("nearby_c2_partly_refresh", NearbyC2PartlyRefreshViewModel.class);
        }
        return null;
    }
}
