package com.bytedance.android.livesdk.dynamic;

import X.C1627510sLS;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("om.bytedance.android.livesdk.dynamic.DynamicService")
/* loaded from: classes34.dex */
public interface IDynamicService extends IService {
    void initRoomContext(Context context, C1627510sLS c1627510sLS, DataCenter dataCenter, boolean z);
}
