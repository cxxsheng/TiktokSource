package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.dynamic.viewmodel.NearbyC2BridgeViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982680bZP {
    @JvmStatic
    public static NearbyC2BridgeViewModel LIZ(Fragment fragment, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (fragment.getActivity() != null) {
            return (NearbyC2BridgeViewModel) ViewModelProviders.of(fragment, new C1007090cCm(pageType)).get("nearby_c2_bridge_vm", NearbyC2BridgeViewModel.class);
        }
        return null;
    }
}
