package X;

import com.bytedance.android.live.broadcastgame.opengame.network.EntranceVisiableResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468490oCy {
    public static C1468480oCx LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1468480oCx c1468480oCx = new C1468480oCx();
        EntranceVisiableResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = EntranceVisiableResponse__ProtoDecoder.meta_magic_box_start_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1468480oCx.LIZIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = EntranceVisiableResponse__ProtoDecoder.meta_entrance_schema_url;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1468480oCx.LIZJ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = EntranceVisiableResponse__ProtoDecoder.meta_disable_entrance;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1468480oCx.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return c1468480oCx;
    }
}
