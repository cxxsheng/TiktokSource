package com.bytedance.android.btm.api.depend;

import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;

/* loaded from: classes46.dex */
public interface IAppLogDepend {
    void onEventV1(EventModelV1 eventModelV1);

    void onEventV3(EventModelV3 eventModelV3);
}
