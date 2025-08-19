package com.bytedance.android.btm.api.inner;

import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;

/* loaded from: classes46.dex */
public interface IAppLog {
    void onEventV1(EventModelV1 eventModelV1);

    void onEventV3(EventModelV3 eventModelV3);
}
