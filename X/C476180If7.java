package X;

import O.O;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsFollowRequester;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0If7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476180If7 extends AbsFollowRequester {
    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getPlatformSessionParam() {
        String platformSession = InnerHostProcessBridge.getPlatformSession(getAppIdParam());
        if (platformSession == null) {
            return "";
        }
        return platformSession;
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappSe.service.AbsFollowRequester
    public final long getAidNumParam() throws ReqParamError {
        try {
            return Long.parseLong(getAidParam());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fo.fol21", "gaidnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw new ReqParamError(O.C("aid (", getAidParam(), ") is not a valid number"));
        }
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappSe.service.AbsFollowRequester
    public final long getDevicesIdNumParam() throws ReqParamError {
        try {
            return Long.parseLong(getDeviceIdParam());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fo.fol21", "gdev4idnum1par", "java/lang/NumberFormatException", ProfileManager.VERSION);
            throw new ReqParamError(O.C("device id(", getDeviceIdParam(), ") is not a valid number"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C476180If7(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final BdpResponse doRequest(String reqName, BdpRequest request) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        Intrinsics.checkNotNullParameter(request, "request");
        int iNetworkId = ((RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class)).networkId();
        RuntimeContextLogService runtimeContextLogService = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
        if (runtimeContextLogService != null) {
            runtimeContextLogService.startNetwork(iNetworkId, request);
        }
        BdpResponse bdpResponseDoRequest = super.doRequest(reqName, request);
        RuntimeContextLogService runtimeContextLogService2 = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
        if (runtimeContextLogService2 != null) {
            String url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "request.url");
            runtimeContextLogService2.finishNetwork(iNetworkId, url, bdpResponseDoRequest);
        }
        return bdpResponseDoRequest;
    }
}
