package X;

import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266760AQt {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomChannelRtcExtInfo__ProtoDecoder.META;
    }

    public static RoomChannelRtcExtInfo LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        RoomChannelRtcExtInfo roomChannelRtcExtInfo = new RoomChannelRtcExtInfo();
        ((ReflectiveFlexDataNode) roomChannelRtcExtInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        RoomChannelRtcExtInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = RoomChannelRtcExtInfo__ProtoDecoder.meta_rtc_ext_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            roomChannelRtcExtInfo.rtcExtInfo = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = RoomChannelRtcExtInfo__ProtoDecoder.meta_live_core_exr_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            roomChannelRtcExtInfo.liveCoreExrInfo = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = RoomChannelRtcExtInfo__ProtoDecoder.meta_rtc_strategy;
        if (dataNode.contains(interfaceC21252217zR3)) {
            roomChannelRtcExtInfo.rtcStrategy = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = RoomChannelRtcExtInfo__ProtoDecoder.meta_public_stream_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            roomChannelRtcExtInfo.publicStreamId = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = RoomChannelRtcExtInfo__ProtoDecoder.meta_link_mic_id_str;
        if (dataNode.contains(interfaceC21252217zR5)) {
            roomChannelRtcExtInfo.linkMicIdStr = (String) dataNode.get(interfaceC21252217zR5);
        }
        return roomChannelRtcExtInfo;
    }
}
