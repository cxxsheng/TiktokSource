package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bP1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976240bP1 {
    public static NearbyDiamondVM LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (NearbyDiamondVM) ViewModelProviders.of(fragment).get(NearbyDiamondVM.class);
    }
}
