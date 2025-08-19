package X;

import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266410APk {
    public static InterfaceC21248117ym LIZIZ() {
        return RivalExtraInfo__ProtoDecoder.META;
    }

    public static RivalExtraInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RivalExtraInfo rivalExtraInfo = new RivalExtraInfo();
        ((ReflectiveFlexDataNode) rivalExtraInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        RivalExtraInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RivalExtraInfo__ProtoDecoder.meta_text;
        if (dataNode.contains(interfaceC21252217zR)) {
            rivalExtraInfo.text = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RivalExtraInfo__ProtoDecoder.meta_text_type;
        if (dataNode.contains(interfaceC21252217zR2)) {
            rivalExtraInfo.text_type = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RivalExtraInfo__ProtoDecoder.meta_label;
        if (dataNode.contains(interfaceC21252217zR3)) {
            rivalExtraInfo.label = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RivalExtraInfo__ProtoDecoder.meta_anchor_layer;
        if (dataNode.contains(interfaceC21252217zR4)) {
            rivalExtraInfo.anchorLayer = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RivalExtraInfo__ProtoDecoder.meta_linker_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            rivalExtraInfo.linkerInfo = (LinkerInfo) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RivalExtraInfo__ProtoDecoder.meta_linkmic_user_settings;
        if (dataNode.contains(interfaceC21252217zR6)) {
            rivalExtraInfo.anchorLinkmicUserSettings = (AnchorLinkmicUserSettings) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RivalExtraInfo__ProtoDecoder.meta_game_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            rivalExtraInfo.gameInfo = (RivalExtraInfo.GameInfo) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = RivalExtraInfo__ProtoDecoder.meta_recommend_info;
        if (dataNode.contains(interfaceC21252217zR8)) {
            rivalExtraInfo.recommendInfo = (String) dataNode.get(interfaceC21252217zR8);
        }
        InterfaceC21252217zR interfaceC21252217zR9 = RivalExtraInfo__ProtoDecoder.meta_from_server_invite_type;
        if (dataNode.contains(interfaceC21252217zR9)) {
            rivalExtraInfo.serverInviteType = ((Integer) dataNode.get(interfaceC21252217zR9)).intValue();
        }
        return rivalExtraInfo;
    }
}
