package com.bytedance.android.ec.local.api;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface IAddressSDKProxy {
    void clearRecord();

    void clearSession();

    void forceActiveAddressExpired();

    JSONObject getAddressState();

    List<JSONObject> getFindAddressRecord();

    boolean isEnableSDK();

    boolean isSettingAvailable();

    void startUpdateCycle();
}
