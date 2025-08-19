package com.bytedance.android.live.room.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.live.room.IVisibilityControlBrickService")
/* loaded from: classes34.dex */
public interface IVisibilityControlBrickService extends IService {
    IVisibilityControlService provideVisibilityControlService(DataCenter dataCenter);

    void releaseService(DataCenter dataCenter);
}
