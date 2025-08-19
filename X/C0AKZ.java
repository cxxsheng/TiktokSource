package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomIMInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIMInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKZ {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomIMInfo__ProtoDecoder.META;
    }

    public static RoomIMInfo LIZ(FlexDataNode dataNode) {
        List<String> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomIMInfo roomIMInfo = new RoomIMInfo();
        RoomIMInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomIMInfo__ProtoDecoder.meta_hide_gift_message;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomIMInfo.hideGiftMessage = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomIMInfo__ProtoDecoder.meta_room_tag;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomIMInfo.roomTag = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomIMInfo__ProtoDecoder.meta_welcome_messages;
        if (dataNode.contains(interfaceC21252217zR3)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR3);
        } else {
            if (roomIMInfo.welcomeMessage == null) {
                arrayList = new ArrayList<>();
            }
            return roomIMInfo;
        }
        roomIMInfo.welcomeMessage = arrayList;
        return roomIMInfo;
    }
}
