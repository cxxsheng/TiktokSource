package X;

import com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265820ANd {
    public static InterfaceC21248117ym LIZIZ() {
        return ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder.META;
    }

    public static C265830ANe LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265830ANe c265830ANe = new C265830ANe();
        ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder.meta_method;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265830ANe.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder.meta_payload;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c265830ANe.LIZIZ = (byte[]) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder.meta_msg_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c265830ANe.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder.meta_msg_type;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c265830ANe.LIZLLL = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ProtoMessageFetchResult_BaseProtoMessage__ProtoDecoder.meta_offset;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c265830ANe.LJ = ((Long) dataNode.get(interfaceC21252217zR5)).longValue();
        }
        return c265830ANe;
    }
}
