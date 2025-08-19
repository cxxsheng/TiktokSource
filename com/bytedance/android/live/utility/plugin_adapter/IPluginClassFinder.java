package com.bytedance.android.live.utility.plugin_adapter;

import com.bytedance.android.live.base.IService;

/* loaded from: classes37.dex */
public interface IPluginClassFinder extends IService {
    boolean enable();

    Class<?> findClass(String str);
}
