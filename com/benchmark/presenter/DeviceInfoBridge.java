package com.benchmark.presenter;

import X.C1791950wcg;
import X.C2268001Dj9;
import com.GlobalProxyLancet;
import com.benchmark.device.BXDeviceInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class DeviceInfoBridge {
    public String getDeviceInfo() throws JSONException {
        JSONObject allDeviceInfoToJson = BXDeviceInfo.getAllDeviceInfoToJson(C2268001Dj9.LJIJI.LIZ);
        C1791950wcg.onEvent("new_device_info", allDeviceInfoToJson);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(allDeviceInfoToJson);
    }
}
