package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC15876063j;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.TextAudioService")
/* loaded from: classes34.dex */
public interface ITextAudioService extends IService {
    AbstractC15876063j getTextAudioManager(DataCenter dataCenter);
}
