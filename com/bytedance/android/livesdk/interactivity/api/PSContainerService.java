package com.bytedance.android.livesdk.interactivity.api;

import X.C1617540s5N;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.Widget;

/* loaded from: classes27.dex */
public class PSContainerService implements IPSContainerService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IPSContainerService
    public Class<? extends Widget> getPublicScreenBottomPlaceHolder() {
        return C1617540s5N.class;
    }

    public PSContainerService() {
        ServiceManager.registerService(IPSContainerService.class, this);
    }
}
