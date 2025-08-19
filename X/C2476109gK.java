package X;

import com.bytedance.android.livesdk.chatroom.model.GameQuizInfo;
import com.bytedance.android.livesdk.chatroom.model.GameQuizInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09gK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476109gK {
    public static InterfaceC21248117ym LIZIZ() {
        return GameQuizInfo__ProtoDecoder.META;
    }

    public static GameQuizInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        GameQuizInfo gameQuizInfo = new GameQuizInfo();
        GameQuizInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = GameQuizInfo__ProtoDecoder.meta_id;
        if (dataNode.contains(interfaceC21252217zR)) {
            gameQuizInfo.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = GameQuizInfo__ProtoDecoder.meta_room_id;
        if (dataNode.contains(interfaceC21252217zR2)) {
            gameQuizInfo.LIZIZ = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = GameQuizInfo__ProtoDecoder.meta_status;
        if (dataNode.contains(interfaceC21252217zR3)) {
            gameQuizInfo.LIZJ = ((Long) dataNode.get(interfaceC21252217zR3)).intValue();
        }
        return gameQuizInfo;
    }
}
