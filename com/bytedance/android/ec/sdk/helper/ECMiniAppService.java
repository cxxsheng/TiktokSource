package com.bytedance.android.ec.sdk.helper;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.host.api.mini.IECHostMiniAppService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECMiniAppService implements IECHostMiniAppService {
    public static final ECMiniAppService INSTANCE = new ECMiniAppService();

    private final IECHostMiniAppService getService() {
        Object iECHostMiniAppService = ECBaseHostService.INSTANCE.getIECHostMiniAppService();
        if (iECHostMiniAppService == null) {
            iECHostMiniAppService = ECServiceManager.INSTANCE.getService(IECHostMiniAppService.class);
        }
        return (IECHostMiniAppService) iECHostMiniAppService;
    }

    @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
    public void preloadMiniApp(String str) {
        getService().preloadMiniApp(str);
    }

    @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
    public boolean openMiniApp(Context context, String str) {
        return getService().openMiniApp(context, str);
    }

    @Override // com.bytedance.android.ec.host.api.mini.IECHostMiniAppService
    public void tryMoveMiniAppActivityToFront(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        getService().tryMoveMiniAppActivityToFront(activity, str);
    }
}
