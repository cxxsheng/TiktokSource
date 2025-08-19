package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.model.RoomModeItem__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261310A5u {
    public static C261320A5v LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C261320A5v c261320A5v = new C261320A5v();
        RoomModeItem__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomModeItem__ProtoDecoder.meta_icon;
        if (dataNode.contains(interfaceC21252217zR)) {
            c261320A5v.LIZLLL = (IImageModel) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomModeItem__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c261320A5v.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomModeItem__ProtoDecoder.meta_interact_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c261320A5v.LIZ = ((Integer) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomModeItem__ProtoDecoder.meta_desc;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c261320A5v.LIZJ = (String) dataNode.get(interfaceC21252217zR4);
        }
        return c261320A5v;
    }
}
