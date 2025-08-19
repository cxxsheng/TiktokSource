package X;

import com.bytedance.android.livesdk.message.model.OfficialChannelForUserMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2472709fm {
    public static InterfaceC21248117ym LIZIZ() {
        return OfficialChannelForUserMessage__ProtoDecoder.META;
    }

    public static C2472809fn LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2472809fn c2472809fn = new C2472809fn();
        OfficialChannelForUserMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OfficialChannelForUserMessage__ProtoDecoder.meta_start_timestamp;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2472809fn.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OfficialChannelForUserMessage__ProtoDecoder.meta_end_timestamp;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2472809fn.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OfficialChannelForUserMessage__ProtoDecoder.meta_max_enter_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2472809fn.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OfficialChannelForUserMessage__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2472809fn.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = OfficialChannelForUserMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2472809fn.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2472809fn;
    }
}
