package com.bytedance.android.live.core;

import X.C1G94;
import X.C909560ZfT;
import android.app.Activity;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.android.livesdkapi.brightness.ILiveBrightnessService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class CommonUtilsServiceImpl implements IUtilsCommonService {
    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public long startTimeOfSDKInitTracer() {
        return C1G94.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public JSONObject nQECommonParamsBuild() {
        return C909560ZfT.LIZ();
    }

    public CommonUtilsServiceImpl() {
        ServiceManager.registerService(IUtilsCommonService.class, this);
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public String getBDNetWorkRequestTag() {
        return (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.live.core.CommonUtilsServiceImpl.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public void showCenterToast(String str) {
        ToastUtil.centerToast(str);
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public float deviceScoreHelperGetScore(boolean z) {
        return DeviceScoreHelper.getScore(z);
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public void runOnUIThread(Function0<Unit> function0) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, function0);
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public <T> T liveClientGetService(Class<T> cls) {
        return (T) LiveClient.get().getService(cls);
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public int liveBrightnessUtilGetSystemValue(Activity activity) {
        ILiveBrightnessService iLiveBrightnessService = (ILiveBrightnessService) ServiceManager.getService(ILiveBrightnessService.class);
        if (iLiveBrightnessService == null) {
            return -1;
        }
        return iLiveBrightnessService.getSystemValue(activity);
    }

    @Override // com.bytedance.android.livesdkapi.api.IUtilsCommonService
    public void showSystemToast(String str, int i) {
        ToastUtil.systemToast(str, i);
    }
}
