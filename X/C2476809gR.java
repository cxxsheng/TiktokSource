package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.OfficialChannelForAnchorMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476809gR {
    public static InterfaceC21248117ym LIZIZ() {
        return OfficialChannelForAnchorMessage__ProtoDecoder.META;
    }

    public static C2476909gS LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2476909gS c2476909gS = new C2476909gS();
        OfficialChannelForAnchorMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = OfficialChannelForAnchorMessage__ProtoDecoder.meta_start_timestamp;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2476909gS.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = OfficialChannelForAnchorMessage__ProtoDecoder.meta_end_timestamp;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2476909gS.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = OfficialChannelForAnchorMessage__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2476909gS.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = OfficialChannelForAnchorMessage__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2476909gS.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = OfficialChannelForAnchorMessage__ProtoDecoder.meta_channel_user;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2476909gS.e = (User) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = OfficialChannelForAnchorMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2476909gS.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2476909gS;
    }
}
