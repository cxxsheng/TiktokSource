package X;

import com.bytedance.android.live.broadcastgame.opengame.network.SubmitReportBaseInfoResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475640oOV {
    public static C1459430nyM LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1459430nyM c1459430nyM = new C1459430nyM();
        SubmitReportBaseInfoResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SubmitReportBaseInfoResponse__ProtoDecoder.meta_report_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1459430nyM.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1459430nyM;
    }
}
