package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.InviteChannelResponse__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580060r6v {
    public static C1580070r6w LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1580070r6w c1580070r6w = new C1580070r6w();
        InviteChannelResponse__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InviteChannelResponse__ProtoDecoder.meta_room_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1580070r6w.LIZJ = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = InviteChannelResponse__ProtoDecoder.meta_share_text;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1580070r6w.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = InviteChannelResponse__ProtoDecoder.meta_invite_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c1580070r6w.LIZ = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return c1580070r6w;
    }
}
