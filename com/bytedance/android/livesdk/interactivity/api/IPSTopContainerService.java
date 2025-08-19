package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1597590rZC;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.PSTopContainerService")
/* loaded from: classes27.dex */
public interface IPSTopContainerService extends IService {
    InterfaceC1597590rZC createPSTopContainer(FrameLayout frameLayout, DataCenter dataCenter);
}
