package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.websocket.IMBusinessWsPayload;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0yIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856460yIj implements InterfaceC20352914dg {
    public static final C1856460yIj a = new C1856460yIj();

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceParam) {
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceParam, "traceParam");
        if (channelMsg.getService() == 1015 && channelMsg.getMethod() == 1) {
            if (!C568800MCl.LJ()) {
                IMLog.e("IMBizWsBridge", "onReceivedMsg but not login");
                return;
            }
            try {
                byte[] payload = channelMsg.getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                IMBusinessWsPayload iMBusinessWsPayload = (IMBusinessWsPayload) GsonUtil.LJ(IMBusinessWsPayload.class, new String(payload, Charsets.UTF_8));
                if (iMBusinessWsPayload != null) {
                    IMLog.i("IMBizWsBridge", "onReceivedMsg: " + iMBusinessWsPayload.getAction());
                    if (iMBusinessWsPayload.getAction() == 1) {
                        RelationFetchManager.LJFF(RelationFetchManager.a, RelationFetchScene.WS_DIFF, false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromWebSocket$1
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                return 1;
                            }
                        }, 6);
                        return;
                    }
                    IMLog.e("IMBizWsBridge", "Unknown action: " + iMBusinessWsPayload.getAction());
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.web3.imb4", "orec3ms", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e("IMBizWsBridge", th);
            }
            IMLog.e("IMBizWsBridge", "onReceivedMsg payload null");
        }
    }
}
