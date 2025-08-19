package com.bytedance.android.ad.sdk.api.pitaya;

import X.C912990Zl0;
import X.InterfaceC21432918nU;
import X.InterfaceC21449618qB;
import com.bytedance.android.ad.sdk.api.pitaya.proxy.PitayaLynxModuleProxy;
import com.bytedance.android.ad.sdk.spi.ReflectServiceFactory;
import org.json.JSONObject;

@ReflectServiceFactory(implClassName = "com.bytedance.android.ad.sdk.pitaya.AdPitayaDependImpl")
/* loaded from: classes40.dex */
public interface IAdPitayaDepend {
    void downloadBusinessPackage(String str);

    void inference(String str, C912990Zl0 c912990Zl0, InterfaceC21432918nU interfaceC21432918nU, JSONObject jSONObject);

    boolean isReady();

    PitayaLynxModuleProxy providePitayaLynxModule();

    void registerOnSetupCallback(InterfaceC21449618qB interfaceC21449618qB);

    void updateBusinessPackage(String str, boolean z);
}
