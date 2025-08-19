package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetChannelUserListResponse_UserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r72, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580130r72 {
    public static C1580140r73 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1580140r73 c1580140r73 = new C1580140r73();
        GetChannelUserListResponse_UserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GetChannelUserListResponse_UserInfo__ProtoDecoder.meta_is_owner;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1580140r73.LIZIZ = ((Boolean) dataNode.get(interfaceC21252217zR)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GetChannelUserListResponse_UserInfo__ProtoDecoder.meta_invited_by;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1580140r73.LIZJ = ((Boolean) dataNode.get(interfaceC21252217zR2)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GetChannelUserListResponse_UserInfo__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1580140r73.LIZ = (User) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GetChannelUserListResponse_UserInfo__ProtoDecoder.meta_need_permit;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1580140r73.LJ = ((Boolean) dataNode.get(interfaceC21252217zR4)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GetChannelUserListResponse_UserInfo__ProtoDecoder.meta_invited_by_nick_name;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c1580140r73.LIZLLL = (String) dataNode.get(interfaceC21252217zR5);
        }
        return c1580140r73;
    }
}
