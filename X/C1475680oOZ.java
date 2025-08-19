package X;

import com.bytedance.android.live.broadcastgame.opengame.network.GetCryptResponse_Crypt__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475680oOZ {
    public static C1474110oM2 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1474110oM2 c1474110oM2 = new C1474110oM2();
        GetCryptResponse_Crypt__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetCryptResponse_Crypt__ProtoDecoder.meta_key;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1474110oM2.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        return c1474110oM2;
    }
}
