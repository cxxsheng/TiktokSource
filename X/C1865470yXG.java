package X;

import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ies.im.core.api.net.NetworkState;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.TraceStruct;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865470yXG extends AbstractC1865510yXK implements InterfaceC20352914dg, InterfaceC1865560yXP {
    public final InterfaceC1837680xoR b;

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    @Override // X.InterfaceC1865560yXP
    public final void LIZLLL(C1865490yXI stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        NetworkState networkState = NetworkState.CONNECTED;
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceStruct) {
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
    }

    public C1865470yXG(String conversationId, long j) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20437814rN.LJII();
        WsDependImpl.a.LJFF(this);
        C20437814rN.LJ();
        NetworkDependImpl.LIZ.LIZ(this);
        InterfaceC1837680xoR interfaceC1837680xoRCreateSimpleMessageModel = SDKManager.o.getIIMSdkModelService().createSimpleMessageModel(conversationId, Long.valueOf(j));
        Intrinsics.checkNotNullExpressionValue(interfaceC1837680xoRCreateSimpleMessageModel, "createSimpleMessageModel(...)");
        this.b = interfaceC1837680xoRCreateSimpleMessageModel;
    }
}
