package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelRoleMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579900r6f {
    public static C1579520r63 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1579520r63 c1579520r63 = new C1579520r63();
        RoomChannelRoleMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelRoleMessage__ProtoDecoder.meta_new_role;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1579520r63.b = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelRoleMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1579520r63.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1579520r63;
    }
}
