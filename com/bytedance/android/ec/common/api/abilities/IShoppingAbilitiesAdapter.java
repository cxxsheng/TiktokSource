package com.bytedance.android.ec.common.api.abilities;

import android.content.Context;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;

/* loaded from: classes7.dex */
public interface IShoppingAbilitiesAdapter {
    void preloadPdpBySchema(Context context, String str, PDPPreloadStrategy pDPPreloadStrategy, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void preloadPdpBySchema$default(IShoppingAbilitiesAdapter iShoppingAbilitiesAdapter, Context context, String str, PDPPreloadStrategy pDPPreloadStrategy, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    pDPPreloadStrategy = null;
                }
                if ((i & 8) != 0) {
                    z = false;
                }
                iShoppingAbilitiesAdapter.preloadPdpBySchema(context, str, pDPPreloadStrategy, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preloadPdpBySchema");
        }
    }
}
