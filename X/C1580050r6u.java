package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelSocialGroupMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580050r6u {
    public static C1580040r6t LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C1580040r6t c1580040r6t = new C1580040r6t();
        RoomChannelSocialGroupMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelSocialGroupMessage__ProtoDecoder.meta_con_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c1580040r6t.b = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelSocialGroupMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c1580040r6t.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR2);
        }
        return c1580040r6t;
    }
}
