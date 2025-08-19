package X;

import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827600xYB implements WsDataReceiveListener {
    public final InterfaceC1827610xYC a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WsDataReceiveListenerProxyKt$unwrap$WsDataReceiveListenerInternal:%s", this.a);
    }

    public C1827600xYB(InterfaceC1827610xYC real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1827600xYB)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1827600xYB) obj).a}, new Object[]{this.a});
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.LIZ(data.getStartDispatchTs(), data.getReceiveDataFromIpcTs(), data.getWsChannelMsg());
    }
}
