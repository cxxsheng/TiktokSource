package com.bytedance.android.livesdk.interactivity.api;

import X.C0AOS;
import X.InterfaceC1595520rVr;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.PinService")
/* loaded from: classes27.dex */
public interface IPinService extends IService {
    InterfaceC1595520rVr getPSPinContainerHighlightProcessor();

    InterfaceC1595520rVr getPinContainerHighlightProcessor();

    boolean hasPinPermission(boolean z);

    void pinComment(C0AOS c0aos);
}
