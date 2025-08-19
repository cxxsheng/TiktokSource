package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.RoomTopMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1B, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1B {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomTopMessage__ProtoDecoder.META;
    }

    public static C0A1C LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C0A1C c0a1c = new C0A1C();
        RoomTopMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomTopMessage__ProtoDecoder.meta_action_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c0a1c.a = (ImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomTopMessage__ProtoDecoder.meta_fold_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c0a1c.b = ((Long) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomTopMessage__ProtoDecoder.meta_display_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c0a1c.c = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomTopMessage__ProtoDecoder.meta_first_title;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c0a1c.d = (Text) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomTopMessage__ProtoDecoder.meta_second_title;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c0a1c.e = (Text) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomTopMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c0a1c.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c0a1c;
    }
}
