package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorBattleSettings__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ARI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARI {
    public static C0ARJ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ARJ c0arj = new C0ARJ();
        AnchorBattleSettings__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorBattleSettings__ProtoDecoder.meta_settings;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0arj.LIZ = (C0ASK) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorBattleSettings__ProtoDecoder.meta_precision_match_settings;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0arj.LIZIZ = (C0ASM) dataNode.get(interfaceC21252217zR2);
        }
        return c0arj;
    }
}
