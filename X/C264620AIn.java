package X;

import com.bytedance.android.livesdk.chatroom.model.interact.VideoEqualRoomRtcInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoEqualRoomRtcInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264620AIn {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoEqualRoomRtcInfo__ProtoDecoder.META;
    }

    public static VideoEqualRoomRtcInfo LIZ(FlexDataNode dataNode) {
        Map<Long, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VideoEqualRoomRtcInfo videoEqualRoomRtcInfo = new VideoEqualRoomRtcInfo();
        ((ReflectiveFlexDataNode) videoEqualRoomRtcInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        VideoEqualRoomRtcInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoEqualRoomRtcInfo__ProtoDecoder.meta_rtc_info_map;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (videoEqualRoomRtcInfo.rtcInfoMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return videoEqualRoomRtcInfo;
        }
        videoEqualRoomRtcInfo.rtcInfoMap = linkedHashMap;
        return videoEqualRoomRtcInfo;
    }
}
