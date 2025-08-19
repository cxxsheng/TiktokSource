package com.alibaba.wireless.security.open.staticdatastore;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;

@InterfacePluginInfo(pluginName = "main")
/* loaded from: classes41.dex */
public interface IStaticDataStoreComponent extends IComponent {
    String getAppKeyByIndex(int i, String str);

    String getExtraData(String str, String str2);

    int getKeyType(String str, String str2);
}
