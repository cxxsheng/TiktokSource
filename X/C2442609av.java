package X;

import com.bytedance.android.livesdk.message.model.RoomGroupChannelNotifyMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2442609av {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomGroupChannelNotifyMessage__ProtoDecoder.META;
    }

    public static C2442709aw LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2442709aw c2442709aw = new C2442709aw();
        RoomGroupChannelNotifyMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomGroupChannelNotifyMessage__ProtoDecoder.meta_group_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2442709aw.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomGroupChannelNotifyMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2442709aw.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c2442709aw;
    }
}
