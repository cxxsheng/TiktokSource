package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelAccessMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579920r6h {
    public static C1579370r5o LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579370r5o c1579370r5o = new C1579370r5o();
        RoomChannelAccessMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelAccessMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579370r5o.b = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelAccessMessage__ProtoDecoder.meta_inviter;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579370r5o.c = (User) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomChannelAccessMessage__ProtoDecoder.meta_type;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1579370r5o.d = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomChannelAccessMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c1579370r5o.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR4);
        }
        return c1579370r5o;
    }
}
