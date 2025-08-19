package com.bytedance.android.digitalman.api;

import X.C1E1L;
import X.InterfaceC2278411Dzw;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.digitalman.api.IDigitalManBaseService")
/* loaded from: classes46.dex */
public interface IDigitalManBaseService extends IService {
    C1E1L initDigitalManAudioNewService();

    InterfaceC2278411Dzw initDigitalManRtcService();
}
