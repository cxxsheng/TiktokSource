package com.bytedance.android.ec.core.utils;

import X.InterfaceC351340DjF;
import com.bytedance.android.ec.host.api.info.IECHostDeviceInfoService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class EComFoldDeviceInfoInjector implements InterfaceC351340DjF {
    public static final EComFoldDeviceInfoInjector LIZ = new EComFoldDeviceInfoInjector();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(18));

    @Override // X.InterfaceC351340DjF
    public final void LIZ(String eventName, JSONObject params) throws JSONException {
        Integer foldType;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy lazy = LIZIZ;
        IECHostDeviceInfoService iECHostDeviceInfoService = (IECHostDeviceInfoService) lazy.getValue();
        Integer foldStatus = null;
        if (iECHostDeviceInfoService != null) {
            foldType = iECHostDeviceInfoService.getFoldType();
        } else {
            foldType = null;
        }
        params.put("ecom_fold_type", foldType);
        IECHostDeviceInfoService iECHostDeviceInfoService2 = (IECHostDeviceInfoService) lazy.getValue();
        if (iECHostDeviceInfoService2 != null) {
            foldStatus = iECHostDeviceInfoService2.getFoldStatus();
        }
        params.put("ecom_fold_status", foldStatus);
    }
}
