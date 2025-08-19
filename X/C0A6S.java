package X;

import com.bytedance.android.livesdk.chatroom.model.interact.VideoDuoBattleLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.VideoDuoBattleLiveCoreInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6S, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6S {
    public static InterfaceC21248117ym LIZIZ() {
        return VideoDuoBattleLiveCoreInfo__ProtoDecoder.META;
    }

    public static VideoDuoBattleLiveCoreInfo LIZ(FlexDataNode dataNode) {
        Map<Long, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        VideoDuoBattleLiveCoreInfo videoDuoBattleLiveCoreInfo = new VideoDuoBattleLiveCoreInfo();
        ((ReflectiveFlexDataNode) videoDuoBattleLiveCoreInfo.getDataNode()).setupFieldValueMapFrom(dataNode);
        VideoDuoBattleLiveCoreInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = VideoDuoBattleLiveCoreInfo__ProtoDecoder.meta_live_core_info_map;
        if (dataNode.contains(interfaceC21252217zR)) {
            linkedHashMap = (Map) dataNode.get(interfaceC21252217zR);
        } else {
            if (videoDuoBattleLiveCoreInfo.liveCoreExtInfoMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            return videoDuoBattleLiveCoreInfo;
        }
        videoDuoBattleLiveCoreInfo.liveCoreExtInfoMap = linkedHashMap;
        return videoDuoBattleLiveCoreInfo;
    }
}
