package X;

import com.bytedance.android.livesdk.chatroom.model.interact.KTVLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiAnchorLinkmicLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.SingingChallengeLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoDuoBattleLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoEqualRoomLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoPositionLiveCoreInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6P, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6P {
    public static InterfaceC21248117ym LIZIZ() {
        return MultiLiveCoreInfo__ProtoDecoder.META;
    }

    public static MultiLiveCoreInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MultiLiveCoreInfo multiLiveCoreInfo = new MultiLiveCoreInfo();
        ((ReflectiveFlexDataNode) multiLiveCoreInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        MultiLiveCoreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MultiLiveCoreInfo__ProtoDecoder.meta_video_position_live_core_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            multiLiveCoreInfo.videoPositionLiveCoreInfo = (VideoPositionLiveCoreInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MultiLiveCoreInfo__ProtoDecoder.meta_scene;
        if (dataNode.contains(interfaceC21252217zR2)) {
            multiLiveCoreInfo.scene = ((Integer) dataNode.get(interfaceC21252217zR2)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = MultiLiveCoreInfo__ProtoDecoder.meta_singing_challenge_live_core_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            multiLiveCoreInfo.singingChallengeLiveCoreInfo = (SingingChallengeLiveCoreInfo) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = MultiLiveCoreInfo__ProtoDecoder.meta_video_equal_room_live_core_info;
        if (dataNode.contains(interfaceC21252217zR4)) {
            multiLiveCoreInfo.videoEqualRoomLiveCoreInfo = (VideoEqualRoomLiveCoreInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = MultiLiveCoreInfo__ProtoDecoder.meta_ktv_live_core_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            multiLiveCoreInfo.ktvLiveCoreInfo = (KTVLiveCoreInfo) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = MultiLiveCoreInfo__ProtoDecoder.meta_video_duo_battle_live_core_info;
        if (dataNode.contains(interfaceC21252217zR6)) {
            multiLiveCoreInfo.videoDuoBattleLiveCoreInfo = (VideoDuoBattleLiveCoreInfo) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = MultiLiveCoreInfo__ProtoDecoder.meta_multi_anchor_linkmic_live_core_info;
        if (dataNode.contains(interfaceC21252217zR7)) {
            multiLiveCoreInfo.multiAnchorLiveCoreInfo = (MultiAnchorLinkmicLiveCoreInfo) dataNode.get(interfaceC21252217zR7);
        }
        return multiLiveCoreInfo;
    }
}
