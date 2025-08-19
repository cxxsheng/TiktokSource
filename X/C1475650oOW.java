package X;

import com.bytedance.android.live.broadcastgame.opengame.network.CheckIndividualPlayerResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475650oOW {
    public static C1475690oOa LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1475690oOa c1475690oOa = new C1475690oOa();
        CheckIndividualPlayerResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CheckIndividualPlayerResponse__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1475690oOa.LIZ = (Boolean) dataNode.get(interfaceC21252217zR);
        }
        return c1475690oOa;
    }
}
