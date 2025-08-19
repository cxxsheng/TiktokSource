package com.bytedance.android.live.misc.impl;

import X.C1E1L;
import X.C1I5G;
import X.C644280P8t;
import X.InterfaceC2278411Dzw;
import com.bytedance.android.digitalman.api.IDigitalManBaseService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes46.dex */
public class DigitalManBaseService implements IDigitalManBaseService {
    @Override // com.bytedance.android.digitalman.api.IDigitalManBaseService
    public C1E1L initDigitalManAudioNewService() {
        return new C1I5G();
    }

    @Override // com.bytedance.android.digitalman.api.IDigitalManBaseService
    public InterfaceC2278411Dzw initDigitalManRtcService() {
        return new C644280P8t();
    }

    public DigitalManBaseService() {
        ServiceManager.registerService(IDigitalManBaseService.class, this);
    }
}
