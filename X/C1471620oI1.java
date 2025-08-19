package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.MemoryAbilityGetStatusResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471620oI1 {
    public static C1471200oHL LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1471200oHL c1471200oHL = new C1471200oHL();
        MemoryAbilityGetStatusResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MemoryAbilityGetStatusResponse__ProtoDecoder.meta_remember_card_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1471200oHL.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MemoryAbilityGetStatusResponse__ProtoDecoder.meta_show_important_card;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1471200oHL.LIZLLL = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MemoryAbilityGetStatusResponse__ProtoDecoder.meta_show_live_data;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1471200oHL.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MemoryAbilityGetStatusResponse__ProtoDecoder.meta_remember_status;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1471200oHL.LIZ = ((Long) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        return c1471200oHL;
    }
}
