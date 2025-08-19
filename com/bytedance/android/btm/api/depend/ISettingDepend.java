package com.bytedance.android.btm.api.depend;

/* loaded from: classes47.dex */
public interface ISettingDepend {
    String getSetting();

    void registerUpdateCallback(OnSettingUpdateCallback onSettingUpdateCallback);
}
