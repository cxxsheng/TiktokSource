package com.bytedance.android.live.service;

import X.InterfaceC1620860sAj;
import X.InterfaceC1620870sAk;
import com.bytedance.android.live.manager.LivePlatformExpWorkshop;
import com.bytedance.android.live.room.api.experience.service.IPlatformExpService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PlatformExpService implements IPlatformExpService {
    public PlatformExpService() {
        ServiceManager.registerService(IPlatformExpService.class, this);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.IPlatformExpService
    public InterfaceC1620860sAj provideWorkshop(InterfaceC1620870sAk expCtx) {
        Intrinsics.checkNotNullParameter(expCtx, "expCtx");
        return new LivePlatformExpWorkshop(expCtx);
    }
}
