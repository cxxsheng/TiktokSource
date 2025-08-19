package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981910bYA {
    public static NearbyC2HomepageRequestViewModel LIZ(Fragment fragment, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (fragment != null && fragment.getActivity() != null) {
            return (NearbyC2HomepageRequestViewModel) ViewModelProviders.of(fragment, new C1007090cCm(pageType)).get(NearbyC2HomepageRequestViewModel.class);
        }
        return null;
    }
}
