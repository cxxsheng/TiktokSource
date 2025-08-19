package X;

import com.bytedance.android.livesdk.message.model.OChannelModifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472509fk {
    public static InterfaceC21248117ym LIZIZ() {
        return OChannelModifyMessage__ProtoDecoder.META;
    }

    public static C2472609fl LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2472609fl c2472609fl = new C2472609fl();
        OChannelModifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OChannelModifyMessage__ProtoDecoder.meta_start_timestamp;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2472609fl.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OChannelModifyMessage__ProtoDecoder.meta_end_timestamp;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2472609fl.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OChannelModifyMessage__ProtoDecoder.meta_channel_uid;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2472609fl.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OChannelModifyMessage__ProtoDecoder.meta_channel_open_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2472609fl.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = OChannelModifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2472609fl.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2472609fl;
    }
}
