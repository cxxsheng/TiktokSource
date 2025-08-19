package com.byted.mgl.merge.base.api.internal;

import com.byted.mgl.merge.base.api.internal.delegate.IDelegateIpc;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService;

/* loaded from: classes4.dex */
public final class BaseInvCallerUtil {
    public static IDelegateIpc getIpcDelegate() {
        return getService().getIpcDelegate();
    }

    public static IBaseInvCallerService getService() {
        return (IBaseInvCallerService) BdpManager.getInst().getService(AMglInvCallerService.class);
    }
}
