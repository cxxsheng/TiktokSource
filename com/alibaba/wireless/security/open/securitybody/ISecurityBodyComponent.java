package com.alibaba.wireless.security.open.securitybody;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import java.util.HashMap;

@InterfacePluginInfo(pluginName = "securitybody")
/* loaded from: classes41.dex */
public interface ISecurityBodyComponent extends IComponent {
    String getSecurityBodyDataEx(String str, String str2, String str3, HashMap<String, String> map, int i, int i2);
}
