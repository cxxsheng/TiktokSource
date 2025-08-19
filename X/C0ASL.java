package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorPrecisionMatchSettings__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASL {
    public static C0ASM LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0ASM c0asm = new C0ASM();
        AnchorPrecisionMatchSettings__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorPrecisionMatchSettings__ProtoDecoder.meta_precision_match_prefer_gender;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0asm.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorPrecisionMatchSettings__ProtoDecoder.meta_precision_match_frequency;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0asm.LIZJ = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorPrecisionMatchSettings__ProtoDecoder.meta_accept_precision_match;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0asm.LIZ = ((Boolean) dataNode.get(interfaceC21252217zR3)).booleanValue();
        }
        return c0asm;
    }
}
