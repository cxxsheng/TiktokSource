package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInvitePrepareContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInvitePrepareContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6O, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6O {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerInvitePrepareContent__ProtoDecoder.META;
    }

    public static LinkerInvitePrepareContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        LinkerInvitePrepareContent linkerInvitePrepareContent = new LinkerInvitePrepareContent();
        ((ReflectiveFlexDataNode) linkerInvitePrepareContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        LinkerInvitePrepareContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerInvitePrepareContent__ProtoDecoder.meta_from_room_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkerInvitePrepareContent.fromRoomId = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerInvitePrepareContent__ProtoDecoder.meta_vendor;
        if (dataNode.contains(interfaceC21252217zR2)) {
            linkerInvitePrepareContent.vendor = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LinkerInvitePrepareContent__ProtoDecoder.meta_sec_from_user_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            linkerInvitePrepareContent.secFromUserId = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LinkerInvitePrepareContent__ProtoDecoder.meta_from_user_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            linkerInvitePrepareContent.fromUserId = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LinkerInvitePrepareContent__ProtoDecoder.meta_from_open_id;
        if (dataNode.contains(interfaceC21252217zR5)) {
            linkerInvitePrepareContent.fromOpenId = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LinkerInvitePrepareContent__ProtoDecoder.meta_count;
        if (dataNode.contains(interfaceC21252217zR6)) {
            linkerInvitePrepareContent.count = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        return linkerInvitePrepareContent;
    }
}
