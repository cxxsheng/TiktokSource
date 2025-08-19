package X;

import com.bytedance.android.livesdk.chatroom.model.interact.VideoEqualRoomLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoEqualRoomLiveCoreInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6T, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6T {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoEqualRoomLiveCoreInfo__ProtoDecoder.META;
    }

    public static VideoEqualRoomLiveCoreInfo LIZ(FlexDataNode dataNode) {
        Map<Long, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VideoEqualRoomLiveCoreInfo videoEqualRoomLiveCoreInfo = new VideoEqualRoomLiveCoreInfo();
        ((ReflectiveFlexDataNode) videoEqualRoomLiveCoreInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        VideoEqualRoomLiveCoreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoEqualRoomLiveCoreInfo__ProtoDecoder.meta_live_core_info_map;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (videoEqualRoomLiveCoreInfo.liveCoreInfoMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return videoEqualRoomLiveCoreInfo;
        }
        videoEqualRoomLiveCoreInfo.liveCoreInfoMap = linkedHashMap;
        return videoEqualRoomLiveCoreInfo;
    }
}
