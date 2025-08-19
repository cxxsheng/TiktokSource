package X;

import com.bytedance.android.live.broadcastgame.opengame.network.GetReportReasonListResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475570oOO {
    public static C1459260ny5 LIZ(FlexDataNode dataNode) {
        List<C1459240ny3> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1459260ny5 c1459260ny5 = new C1459260ny5();
        GetReportReasonListResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetReportReasonListResponse__ProtoDecoder.meta_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (c1459260ny5.LIZ == null) {
                arrayList = new ArrayList<>();
            }
            return c1459260ny5;
        }
        c1459260ny5.LIZ = arrayList;
        return c1459260ny5;
    }
}
