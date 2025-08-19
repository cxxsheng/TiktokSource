package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.GameChannelMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475709gG {
    public static InterfaceC21248117ym LIZIZ() {
        return GameChannelMessage__ProtoDecoder.META;
    }

    public static C2475809gH LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2475809gH c2475809gH = new C2475809gH();
        GameChannelMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameChannelMessage__ProtoDecoder.meta_game_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2475809gH.a = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameChannelMessage__ProtoDecoder.meta_message_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2475809gH.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameChannelMessage__ProtoDecoder.meta_extra;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2475809gH.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = GameChannelMessage__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2475809gH.d = (User) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = GameChannelMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2475809gH.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR5);
        }
        return c2475809gH;
    }
}
