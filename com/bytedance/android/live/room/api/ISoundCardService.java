package com.bytedance.android.live.room.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.room.discovery.SoundCardService")
/* loaded from: classes25.dex */
public interface ISoundCardService extends IService {
    void closeSoundCardMode();
}
