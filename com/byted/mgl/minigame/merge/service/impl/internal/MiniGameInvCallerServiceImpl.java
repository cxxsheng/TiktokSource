package com.byted.mgl.minigame.merge.service.impl.internal;

import X.C486560Ivr;
import com.byted.mgl.merge.appbase.service.api.internal.IAppBaseInvCallerService;
import com.byted.mgl.merge.base.api.internal.delegate.IDelegateIpc;
import com.byted.mgl.minigame.merge.art.host.event.HostEventMainProcMgr;
import com.byted.mgl.minigame.merge.service.impl.internal.delegate.DelegateIpc;
import com.byted.mgl.minigame.merge.util.GameHostAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.hostmethod.BdpHostMethodIpcProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameInvCallerServiceImpl extends IAppBaseInvCallerService {
    public final Lazy mDelegateIpc$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(4));

    @Override // com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService
    public String getDeviceId() {
        return GameHostAppInfoUtil.INSTANCE.getDeviceId();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService
    public String getInstallId() {
        return GameHostAppInfoUtil.INSTANCE.getInstallId();
    }

    @Override // com.byted.mgl.merge.base.api.internal.IBaseInvCallerService
    public IDelegateIpc getIpcDelegate() {
        return getMDelegateIpc();
    }

    private final DelegateIpc getMDelegateIpc() {
        return (DelegateIpc) this.mDelegateIpc$delegate.getValue();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService
    public void dispatchHostEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HostEventMainProcMgr.INSTANCE.dispatchHostEvent(eventName, jSONObject);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService
    public BdpHostMethodResult callHostMethodInMainProc(String methodName, JSONObject params) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            BdpHostMethodIpcProvider bdpHostMethodIpcProvider = (BdpHostMethodIpcProvider) C486560Ivr.LIZ.LIZIZ.create(BdpHostMethodIpcProvider.class);
            if (bdpHostMethodIpcProvider != null) {
                BdpHostMethodResult bdpHostMethodResultCallHostMethodInMainProcessSync = bdpHostMethodIpcProvider.callHostMethodInMainProcessSync(methodName, params);
                if (bdpHostMethodResultCallHostMethodInMainProcessSync != null) {
                    return bdpHostMethodResultCallHostMethodInMainProcessSync;
                }
            }
        } catch (IpcException e) {
            BdpLogger.e("MiniGameInvCallerServiceImpl", "callHostMethodInMainProc ipc error", e);
        }
        BdpHostMethodResult bdpHostMethodResultBuild = BdpHostMethodResult.Builder.createFail("ipc failure").build();
        Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultBuild, "buildIpcFailure()");
        return bdpHostMethodResultBuild;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService
    public void callHostMethodInMainProc(String methodName, JSONObject jSONObject, final BdpHostMethodCallback callback) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpHostMethodIpcProvider bdpHostMethodIpcProvider = (BdpHostMethodIpcProvider) C486560Ivr.LIZ.LIZIZ.create(BdpHostMethodIpcProvider.class);
        if (bdpHostMethodIpcProvider == null) {
            callback.onResponse(BdpHostMethodResult.Builder.createFail("host method not found in main process").build());
        } else {
            bdpHostMethodIpcProvider.callHostMethodInMainProcessAsync(methodName, jSONObject, new IpcBaseCallback<BdpHostMethodResult>() { // from class: com.byted.mgl.minigame.merge.service.impl.internal.MiniGameInvCallerServiceImpl.callHostMethodInMainProc.1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, BdpHostMethodResult bdpHostMethodResult) {
                    if (i == 100 && bdpHostMethodResult != null) {
                        callback.onResponse(bdpHostMethodResult);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("callHostMethodInMainProcessAsync ipc error, code=");
                    sb.append(i);
                    sb.append(", msg=");
                    sb.append(str);
                    BdpLogger.e("MiniGameInvCallerServiceImpl", StringBuilderCache.release(sb));
                    callback.onResponse(BdpHostMethodResult.Builder.createFail("ipc failure").build());
                }
            });
        }
    }
}
