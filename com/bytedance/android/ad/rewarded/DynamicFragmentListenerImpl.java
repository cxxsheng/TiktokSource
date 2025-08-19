package com.bytedance.android.ad.rewarded;

import X.C21458218rZ;
import X.C21462818sJ;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ad.rewarded.api.IFallbackCallBack;
import com.ss.android.excitingvideo.IDynamicAdListener;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DynamicFragmentListenerImpl implements IDynamicAdListener {
    @Override // com.ss.android.excitingvideo.IDynamicAdListener
    public Fragment createDynamicAdFragment(C21458218rZ dynamicAdFragmentBuilder, IFallbackCallBack fallbackCallBack) {
        Intrinsics.checkNotNullParameter(dynamicAdFragmentBuilder, "dynamicAdFragmentBuilder");
        Intrinsics.checkNotNullParameter(fallbackCallBack, "fallbackCallBack");
        C21462818sJ c21462818sJ = new C21462818sJ();
        c21462818sJ.setParamsModel(dynamicAdFragmentBuilder.LIZ, dynamicAdFragmentBuilder.LIZIZ);
        c21462818sJ.c = fallbackCallBack;
        c21462818sJ.f4481t = dynamicAdFragmentBuilder.LIZJ;
        IRewardOneMoreFragmentListener iRewardOneMoreFragmentListener = dynamicAdFragmentBuilder.LIZLLL;
        c21462818sJ.u = iRewardOneMoreFragmentListener;
        if (iRewardOneMoreFragmentListener != null) {
            c21462818sJ.v = iRewardOneMoreFragmentListener.getRewardOnceMoreAdParams();
        }
        c21462818sJ.M = dynamicAdFragmentBuilder.LJ;
        return c21462818sJ;
    }
}
