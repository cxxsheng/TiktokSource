package com.bytedance.android.ec.common.api.opt;

import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECLiveClearScreen {
    public static final ECLiveClearScreen INSTANCE = new ECLiveClearScreen();

    public final void updateProductDetailStatus(boolean z, int i) {
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECServiceManager.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            iLiveCommerceService.updateProductDetailStatus(z, i);
        }
    }

    public final void clearScreen(int i, String upon) {
        Intrinsics.checkNotNullParameter(upon, "upon");
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECServiceManager.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            iLiveCommerceService.clearScreenUpon(i, upon);
        }
    }
}
