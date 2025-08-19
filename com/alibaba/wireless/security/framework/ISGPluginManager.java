package com.alibaba.wireless.security.framework;

/* loaded from: classes41.dex */
public interface ISGPluginManager {
    <T> T getInterface(Class<T> cls);

    String getMainPluginName();

    ISGPluginInfo getPluginInfo(String str);

    IRouterComponent getRouter();
}
