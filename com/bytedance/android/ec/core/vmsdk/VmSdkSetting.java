package com.bytedance.android.ec.core.vmsdk;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public final class VmSdkSetting {
    public static final VmSdkSetting LIZ = new VmSdkSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((VmSdkSetting$config$2) new Function0<VmSdkResourceConfig>() { // from class: com.bytedance.android.ec.core.vmsdk.VmSdkSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ VmSdkResourceConfig invoke() {
            Json json = Json.INSTANCE;
            String ecom_vmsdk_resources_config = ECSettingKeys.getECOM_VMSDK_RESOURCES_CONFIG();
            json.getClass();
            return (VmSdkResourceConfig) GsonProtectorUtils.fromJson((Gson) Json.LIZ.getValue(), ecom_vmsdk_resources_config, VmSdkResourceConfig.class);
        }
    });

    public static final VmSdkResourceConfig getECOM_VMSDK_RESOURCES_CONFIG() {
        Object objCreateFailure;
        Object vmSdkSetting;
        Object obj = null;
        try {
            IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService != null) {
                vmSdkSetting = eCLocalService.getVmSdkSetting();
            } else {
                vmSdkSetting = null;
            }
            if (vmSdkSetting instanceof VmSdkResourceConfig) {
                objCreateFailure = (VmSdkResourceConfig) vmSdkSetting;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.vms.vms3", "get3vmsres22con7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        VmSdkResourceConfig vmSdkResourceConfig = (VmSdkResourceConfig) obj;
        if (vmSdkResourceConfig == null) {
            LIZ.getClass();
            return (VmSdkResourceConfig) LIZIZ.getValue();
        }
        return vmSdkResourceConfig;
    }
}
