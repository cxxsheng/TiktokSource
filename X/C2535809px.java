package X;

import com.bytedance.android.livesdk.message.model.CrossRoomRTCInfoContent;
import com.bytedance.android.livesdk.message.model.CrossRoomRTCInfoContent__ProtoDecoder;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2535809px {
    public static InterfaceC21248117ym LIZIZ() {
        return CrossRoomRTCInfoContent__ProtoDecoder.META;
    }

    public static CrossRoomRTCInfoContent LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        CrossRoomRTCInfoContent crossRoomRTCInfoContent = new CrossRoomRTCInfoContent();
        ((ReflectiveFlexDataNode) crossRoomRTCInfoContent.getDataNode()).setupFieldValueMapFrom(dataNode);
        CrossRoomRTCInfoContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = CrossRoomRTCInfoContent__ProtoDecoder.meta_multi_channel_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            crossRoomRTCInfoContent.multiChannelInfo = (MultiChannelInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = CrossRoomRTCInfoContent__ProtoDecoder.meta_other_multi_channel_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            crossRoomRTCInfoContent.otherMultiChannelInfo = (MultiChannelInfo) dataNode.get(interfaceC21252217zR2);
        }
        return crossRoomRTCInfoContent;
    }
}
