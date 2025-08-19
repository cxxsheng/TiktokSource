package X;

import com.bytedance.android.livesdkapi.depend.model.live.LowPcuGuideData;
import com.bytedance.android.livesdkapi.depend.model.live.PSSelectedMessageInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenSpeedConfig;
import com.bytedance.android.livesdkapi.depend.model.live.RoomInteractData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomInteractData__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264820AJh {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomInteractData__ProtoDecoder.META;
    }

    public static RoomInteractData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomInteractData roomInteractData = new RoomInteractData();
        RoomInteractData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomInteractData__ProtoDecoder.meta_input_default_config;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomInteractData.LJ = (C2534109pg) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomInteractData__ProtoDecoder.meta_public_room_intro_label;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomInteractData.LIZLLL = (RoomIntroLabel) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomInteractData__ProtoDecoder.meta_public_screen_speed_conf;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomInteractData.LIZJ = (PublicScreenSpeedConfig) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomInteractData__ProtoDecoder.meta_featured_public_screen_data;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomInteractData.selectedMessageInfo = (PSSelectedMessageInfo) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomInteractData__ProtoDecoder.meta_low_pcu_guide_info;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomInteractData.LJFF = (LowPcuGuideData) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = RoomInteractData__ProtoDecoder.meta_landscape_comment_style;
        if (dataNode.contains(interfaceC21252217zR6)) {
            roomInteractData.LIZ = ((Long) dataNode.get(interfaceC21252217zR6)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR7 = RoomInteractData__ProtoDecoder.meta_vs_component_extra;
        if (dataNode.contains(interfaceC21252217zR7)) {
            roomInteractData.LIZIZ = (IEpisodeExtraInfo) dataNode.get(interfaceC21252217zR7);
        }
        return roomInteractData;
    }
}
