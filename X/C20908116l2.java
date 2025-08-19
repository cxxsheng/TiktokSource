package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16l2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C20908116l2 implements InterfaceC20957416sz {
    @Override // X.InterfaceC20957416sz
    public void E(C20908016l1 leaveParams, Throwable th) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
    }

    @Override // X.InterfaceC20957416sz
    public void F(C14P7 joinChannelParams, ExtraResponse<IAnchorJoinChannelResultBridge, Extra> response) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC20957416sz
    public void G(C20908016l1 leaveParams, ExtraResponse<ILinkLeaveResultBridge, Extra> extraResponse) {
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
    }

    @Override // X.InterfaceC20957416sz
    public void LLZZLLIL(C20931516oo finishParams, Throwable th) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
    }

    @Override // X.InterfaceC20957416sz
    public void d(C20931516oo finishParams) {
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
    }

    @Override // X.InterfaceC20957416sz
    public void o(C14P7 joinChannelParams, Throwable th) {
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
    }
}
