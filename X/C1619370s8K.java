package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ASTNode__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s8K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619370s8K {
    public static C1619360s8J LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1619360s8J c1619360s8J = new C1619360s8J();
        ASTNode__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ASTNode__ProtoDecoder.meta_node_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1619360s8J.LIZ = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ASTNode__ProtoDecoder.meta_bool_node;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1619360s8J.LIZIZ = (C1619500s8X) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ASTNode__ProtoDecoder.meta_int64_node;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1619360s8J.LIZJ = (C1619320s8F) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ASTNode__ProtoDecoder.meta_float64_node;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1619360s8J.LIZLLL = (C1619300s8D) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ASTNode__ProtoDecoder.meta_string_node;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1619360s8J.LJ = (C1619330s8G) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ASTNode__ProtoDecoder.meta_binary_node;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c1619360s8J.LJFF = (C1619250s88) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = ASTNode__ProtoDecoder.meta_unary_node;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c1619360s8J.LJI = (C1619270s8A) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = ASTNode__ProtoDecoder.meta_call_node;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c1619360s8J.LJII = (C1619390s8M) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = ASTNode__ProtoDecoder.meta_identifier_node;
        if (dataNode.contains(interfaceC21252217zR9)) {
            c1619360s8J.LJIIIIZZ = (C1619310s8E) dataNode.get(interfaceC21252217zR9);
        }
        InterfaceC21252217zR interfaceC21252217zR10 = ASTNode__ProtoDecoder.meta_condition_node;
        if (dataNode.contains(interfaceC21252217zR10)) {
            c1619360s8J.LJIIIZ = (C1619260s89) dataNode.get(interfaceC21252217zR10);
        }
        InterfaceC21252217zR interfaceC21252217zR11 = ASTNode__ProtoDecoder.meta_pair_node;
        if (dataNode.contains(interfaceC21252217zR11)) {
            c1619360s8J.LJIIJ = (C1619290s8C) dataNode.get(interfaceC21252217zR11);
        }
        InterfaceC21252217zR interfaceC21252217zR12 = ASTNode__ProtoDecoder.meta_map_node;
        if (dataNode.contains(interfaceC21252217zR12)) {
            c1619360s8J.LJIIJJI = (C1619600s8h) dataNode.get(interfaceC21252217zR12);
        }
        InterfaceC21252217zR interfaceC21252217zR13 = ASTNode__ProtoDecoder.meta_array_node;
        if (dataNode.contains(interfaceC21252217zR13)) {
            c1619360s8J.LJIIL = (C1619380s8L) dataNode.get(interfaceC21252217zR13);
        }
        return c1619360s8J;
    }
}
