package X;

import com.bytedance.android.livesdk.chatroom.model.MultiAnchorLinkmicRtcLiveCoreData;
import com.bytedance.android.livesdk.chatroom.model.MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265100AKj {
    public static InterfaceC21248117ym LIZIZ() {
        return MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder.META;
    }

    public static MultiAnchorLinkmicRtcLiveCoreData LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        MultiAnchorLinkmicRtcLiveCoreData multiAnchorLinkmicRtcLiveCoreData = new MultiAnchorLinkmicRtcLiveCoreData();
        ((ReflectiveFlexDataNode) multiAnchorLinkmicRtcLiveCoreData.getDataNode()).setupFieldValueMapFrom(dataNode);
        MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder.meta_multi_rtc_info;
        if (dataNode.contains(interfaceC21252217zR)) {
            multiAnchorLinkmicRtcLiveCoreData.mRtcInfo = (MultiRtcInfo) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = MultiAnchorLinkmicRtcLiveCoreData__ProtoDecoder.meta_multi_live_core_info;
        if (dataNode.contains(interfaceC21252217zR2)) {
            multiAnchorLinkmicRtcLiveCoreData.mLiveCoreInfo = (MultiLiveCoreInfo) dataNode.get(interfaceC21252217zR2);
        }
        return multiAnchorLinkmicRtcLiveCoreData;
    }
}
