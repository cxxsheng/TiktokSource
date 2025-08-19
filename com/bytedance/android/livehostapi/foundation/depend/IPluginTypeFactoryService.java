package com.bytedance.android.livehostapi.foundation.depend;

import com.bytedance.android.live.base.IService;

/* loaded from: classes46.dex */
public interface IPluginTypeFactoryService extends IService {
    IPluginType create(IPluginType iPluginType, String str, boolean z, String str2);

    boolean isRegister(IPluginType iPluginType);
}
