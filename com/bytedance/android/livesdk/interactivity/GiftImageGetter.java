package com.bytedance.android.livesdk.interactivity;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IGiftImageGetter;

/* loaded from: classes27.dex */
public class GiftImageGetter implements IGiftImageGetter {
    @Override // com.bytedance.android.livesdk.interactivity.service.textrender.inject.IGiftImageGetter
    public IImageModel getGiftImage(long j) {
        ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById = ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).findLiteGiftById(j);
        if (iLiteGiftProtocolFindLiteGiftById != null) {
            return iLiteGiftProtocolFindLiteGiftById.getImage();
        }
        return null;
    }
}
