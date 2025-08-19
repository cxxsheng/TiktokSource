package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.VirtualInteractService")
/* loaded from: classes25.dex */
public interface IVirtualInteractService extends IService {
    BaseStatefulMethod<?, ?> getCreateActorMethod();

    BaseStatefulMethod<?, ?> getInteractionCommandMethod();
}
