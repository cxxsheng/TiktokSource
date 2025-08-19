package X;

import com.bytedance.android.live.base.model.FlexImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.RoomPushMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2572709vu {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomPushMessage__ProtoDecoder.META;
    }

    public static C2572809vv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2572809vv c2572809vv = new C2572809vv();
        RoomPushMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomPushMessage__ProtoDecoder.meta_color;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2572809vv.b = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomPushMessage__ProtoDecoder.meta_action_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2572809vv.e = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomPushMessage__ProtoDecoder.meta_action_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2572809vv.f = ((Long) dataNode.get(interfaceC21252217zR3)).toString();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomPushMessage__ProtoDecoder.meta_push_message_display_time;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2572809vv.g = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomPushMessage__ProtoDecoder.meta_new_background_image;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2572809vv.i = (FlexImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomPushMessage__ProtoDecoder.meta_action_icon;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2572809vv.j = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomPushMessage__ProtoDecoder.meta_source;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2572809vv.k = (String) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RoomPushMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR8)) {
            c2572809vv.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR8);
        }
        return c2572809vv;
    }
}
