package X;

import com.bytedance.android.livesdk.chatroom.model.AnchorJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.AnchorJoinChannelResult__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.MultiAnchorLinkmicRtcLiveCoreData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALN {
    public static InterfaceC21248117ym LIZIZ() {
        return AnchorJoinChannelResult__ProtoDecoder.META;
    }

    public static AnchorJoinChannelResult LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        AnchorJoinChannelResult anchorJoinChannelResult = new AnchorJoinChannelResult();
        ((ReflectiveFlexDataNode) anchorJoinChannelResult.getDataNode()).setupFieldValueMapFrom(dataNode);
        AnchorJoinChannelResult__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = AnchorJoinChannelResult__ProtoDecoder.meta_rtc_live_core_data;
        if (dataNode.contains(interfaceC21252217zR)) {
            anchorJoinChannelResult.mRtcLiveCoreData = (MultiAnchorLinkmicRtcLiveCoreData) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = AnchorJoinChannelResult__ProtoDecoder.meta_anchor_ui_layout;
        if (dataNode.contains(interfaceC21252217zR2)) {
            anchorJoinChannelResult.mMultiDefaultAnchorLayout = ((Integer) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = AnchorJoinChannelResult__ProtoDecoder.meta_layout_info;
        if (dataNode.contains(interfaceC21252217zR3)) {
            anchorJoinChannelResult.mAnchorLayOutInfo = (IAnchorLayoutInfoBridge) dataNode.get(interfaceC21252217zR3);
        }
        return anchorJoinChannelResult;
    }
}
