package X;

import android.os.Bundle;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2;
import com.bytedance.locallife.aweme.groupon.container.impl.model.LaunchParams;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bjr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989160bjr {
    public static NearbyC2FragmentV2 LIZ(LaunchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        NearbyPageType nearbyPageType = params.a;
        if (C995620buH.LIZLLL()) {
            C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
            NLynxShotHelper.LJIIIZ(nearbyPageType);
        }
        NearbyC2FragmentV2 nearbyC2FragmentV2 = new NearbyC2FragmentV2();
        nearbyC2FragmentV2.KV(nearbyPageType);
        Bundle bundle = new Bundle();
        bundle.putParcelable("nearby_c2_launch_params", params);
        nearbyC2FragmentV2.setArguments(bundle);
        return nearbyC2FragmentV2;
    }
}
