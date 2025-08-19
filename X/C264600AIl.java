package X;

import com.bytedance.android.livesdk.chatroom.model.interact.CrossRoomLinkmicRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.GameBarrageRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.SingingChallengeRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoDuoBattleRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoEqualRoomRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoPositionRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264600AIl {
    public static InterfaceC21248117ym LIZIZ() {
        return MultiRtcInfo__ProtoDecoder.META;
    }

    public static MultiRtcInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MultiRtcInfo multiRtcInfo = new MultiRtcInfo();
        ((ReflectiveFlexDataNode) multiRtcInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        MultiRtcInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MultiRtcInfo__ProtoDecoder.meta_video_duo_battle_rtc_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            multiRtcInfo.videoDuoBattleRtcInfo = (VideoDuoBattleRtcInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MultiRtcInfo__ProtoDecoder.meta_cross_room_linkmic_rtc_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            multiRtcInfo.crossRoomLinkmicRtcInfo = (CrossRoomLinkmicRtcInfo) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MultiRtcInfo__ProtoDecoder.meta_singing_challenge_rtc_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            multiRtcInfo.singingChallengeRtcInfo = (SingingChallengeRtcInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MultiRtcInfo__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR4)) {
            multiRtcInfo.scene = ((Integer) dataNode.get(interfaceC21252217zR4)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = MultiRtcInfo__ProtoDecoder.meta_game_barrage_rtc_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            multiRtcInfo.gameBarrageRtcInfo = (GameBarrageRtcInfo) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = MultiRtcInfo__ProtoDecoder.meta_video_position_rtc_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            multiRtcInfo.videoPositionRtcInfo = (VideoPositionRtcInfo) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = MultiRtcInfo__ProtoDecoder.meta_multi_anchor_linkmic_rtc_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            multiRtcInfo.mMultiAnchorLinkmicRtcInfo = (MultiAnchorLinkmicRtcInfo) dataNode.get(interfaceC21252217zR7);
        }
        InterfaceC21252217zR interfaceC21252217zR8 = MultiRtcInfo__ProtoDecoder.meta_video_equal_room_rtc_info;
        if (dataNode.contains(interfaceC21252217zR8)) {
            multiRtcInfo.videoEqualRoomRtcInfo = (VideoEqualRoomRtcInfo) dataNode.get(interfaceC21252217zR8);
        }
        return multiRtcInfo;
    }
}
