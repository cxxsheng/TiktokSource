package X;

import com.bytedance.android.livesdk.chatroom.model.GameQuizInfo;
import com.bytedance.android.livesdk.message.model.GameQuizMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2475909gI {
    public static InterfaceC21248117ym LIZIZ() {
        return GameQuizMessage__ProtoDecoder.META;
    }

    public static C2476009gJ LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2476009gJ c2476009gJ = new C2476009gJ();
        GameQuizMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameQuizMessage__ProtoDecoder.meta_prev_status;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2476009gJ.a = ((Long) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameQuizMessage__ProtoDecoder.meta_game_quiz_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2476009gJ.b = (GameQuizInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameQuizMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2476009gJ.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR3);
        }
        return c2476009gJ;
    }
}
