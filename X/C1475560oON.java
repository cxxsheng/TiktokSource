package X;

import com.bytedance.android.live.broadcastgame.opengame.network.GetReportReasonListResponse_ReasonInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oON, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475560oON {
    public static C1459240ny3 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1459240ny3 c1459240ny3 = new C1459240ny3();
        GetReportReasonListResponse_ReasonInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetReportReasonListResponse_ReasonInfo__ProtoDecoder.meta_reason_desc;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1459240ny3.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GetReportReasonListResponse_ReasonInfo__ProtoDecoder.meta_reason_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1459240ny3.LIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        return c1459240ny3;
    }
}
