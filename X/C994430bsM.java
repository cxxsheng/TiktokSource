package X;

import android.os.Bundle;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyContainerFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994430bsM {
    public static NearbyContainerFragment LIZ(LaunchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        NearbyContainerFragment nearbyContainerFragment = new NearbyContainerFragment();
        nearbyContainerFragment.f9271m = params.a;
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_nearby_container_launch_params", params);
        nearbyContainerFragment.setArguments(bundle);
        return nearbyContainerFragment;
    }
}
