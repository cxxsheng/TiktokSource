package com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.api;

import X.AbstractC1586930rI0;
import X.InterfaceC1578460r4L;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.PSOperatePanelService")
/* loaded from: classes27.dex */
public interface IPSOperatePanelService extends IService {
    void openOperatePanel(IBaseLiveMessage iBaseLiveMessage, Context context, AbstractC1586930rI0 abstractC1586930rI0, InterfaceC1578460r4L interfaceC1578460r4L);
}
