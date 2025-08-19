package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384361IFj {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.META;
    }

    public static RoomAuthStatus.RoomAuthSpecialStyle LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle = new RoomAuthStatus.RoomAuthSpecialStyle();
        ((ReflectiveFlexDataNode) roomAuthSpecialStyle.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.meta_RoomChannel;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomAuthSpecialStyle.roomChannel = (RoomAuthStatus.Style) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.meta_Chat;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomAuthSpecialStyle.chatStyle = (RoomAuthStatus.Style) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.meta_Share;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomAuthSpecialStyle.shareStyle = (RoomAuthStatus.Style) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.meta_Landscape;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomAuthSpecialStyle.landscapeStyle = (RoomAuthStatus.Style) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.meta_Like;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomAuthSpecialStyle.likeStyle = (RoomAuthStatus.Style) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder.meta_CastScreenAuth;
        if (dataNode.contains(interfaceC21252217zR6)) {
            roomAuthSpecialStyle.castScreenAuth = (RoomAuthStatus.Style) dataNode.get(interfaceC21252217zR6);
        }
        return roomAuthSpecialStyle;
    }
}
