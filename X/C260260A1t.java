package X;

import com.bytedance.android.livesdk.chatroom.model.BaseProtoMessage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260260A1t {
    public static InterfaceC21248117ym LIZIZ() {
        return BaseProtoMessage__ProtoDecoder.META;
    }

    public static C260270A1u LIZ(FlexDataNode dataNode) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C260270A1u c260270A1u = new C260270A1u();
        BaseProtoMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BaseProtoMessage__ProtoDecoder.meta_method;
        if (dataNode.contains(interfaceC21252217zR)) {
            c260270A1u.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = BaseProtoMessage__ProtoDecoder.meta_payload;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c260270A1u.LIZIZ = (byte[]) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = BaseProtoMessage__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c260270A1u.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = BaseProtoMessage__ProtoDecoder.meta_msg_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c260270A1u.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = BaseProtoMessage__ProtoDecoder.meta_offset;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c260270A1u.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = BaseProtoMessage__ProtoDecoder.meta_message_extra;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR6);
        } else {
            if (c260270A1u.LJFF == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return c260270A1u;
        }
        c260270A1u.LJFF = linkedHashMap;
        return c260270A1u;
    }
}
