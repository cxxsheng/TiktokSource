package com.bytedance.android.livesdk.interactivity.api;

import X.InterfaceC1597590rZC;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PSTopContainerService implements IPSTopContainerService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IPSTopContainerService
    public InterfaceC1597590rZC createPSTopContainer(FrameLayout rootView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new PSTopContainer(rootView, dataCenter);
    }
}
