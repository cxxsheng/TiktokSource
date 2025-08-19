package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2473509fu {
    public static InterfaceC21248117ym LIZIZ() {
        return ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.META;
    }

    public static C2473609fv LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2473609fv c2473609fv = new C2473609fv();
        ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.meta_owner_user_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2473609fv.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2473609fv.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.meta_room_title;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2473609fv.LIZJ = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.meta_avatar_thumb;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2473609fv.LIZLLL = (ImageModel) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.meta_avatar_medium;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2473609fv.LJ = (ImageModel) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder.meta_avatar_large;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2473609fv.LJFF = (ImageModel) dataNode.get(interfaceC21252217zR6);
        }
        return c2473609fv;
    }
}
