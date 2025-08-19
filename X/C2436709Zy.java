package X;

import com.bytedance.android.livesdk.message.model.DecorationModifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2436709Zy {
    public static InterfaceC21248117ym LIZIZ() {
        return DecorationModifyMessage__ProtoDecoder.META;
    }

    public static C2436809Zz LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2436809Zz c2436809Zz = new C2436809Zz();
        DecorationModifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = DecorationModifyMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2436809Zz.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = DecorationModifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2436809Zz.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2436809Zz;
    }
}
