package com.bytedance.android.livesdk.interactivity.service.textrender.inject;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.GiftImageGetter")
/* loaded from: classes27.dex */
public interface IGiftImageGetter extends IService {
    IImageModel getGiftImage(long j);
}
