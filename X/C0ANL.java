package X;

import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo_GameInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ANL, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANL {
    public static InterfaceC21248117ym LIZIZ() {
        return RivalExtraInfo_GameInfo__ProtoDecoder.META;
    }

    public static RivalExtraInfo.GameInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RivalExtraInfo.GameInfo gameInfo = new RivalExtraInfo.GameInfo();
        ((ReflectiveFlexDataNode) gameInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        RivalExtraInfo_GameInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RivalExtraInfo_GameInfo__ProtoDecoder.meta_game_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            gameInfo.gameText = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RivalExtraInfo_GameInfo__ProtoDecoder.meta_game_name;
        if (dataNode.contains(interfaceC21252217zR2)) {
            gameInfo.gameName = (String) dataNode.get(interfaceC21252217zR2);
        }
        return gameInfo;
    }
}
