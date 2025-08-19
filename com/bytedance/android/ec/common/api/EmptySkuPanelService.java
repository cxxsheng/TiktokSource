package com.bytedance.android.ec.common.api;

import com.bytedance.android.ec.model.sku.UpdatedSkuPanelInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EmptySkuPanelService implements ISkuPanelService {
    public static final EmptySkuPanelService INSTANCE = new EmptySkuPanelService();

    @Override // com.bytedance.android.ec.common.api.ISkuPanelService
    public final String getProductId() {
        return "";
    }

    @Override // com.bytedance.android.ec.common.api.ISkuPanelService
    public final void updateCampaign(UpdatedSkuPanelInfo updatedSkuPanelInfo) {
        Intrinsics.checkNotNullParameter(updatedSkuPanelInfo, "updatedSkuPanelInfo");
    }
}
