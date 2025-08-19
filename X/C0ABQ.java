package X;

import com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime;
import com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ABQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABQ {
    public static SegmentFlowTime LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        SegmentFlowTime segmentFlowTime = new SegmentFlowTime();
        ((ReflectiveFlexDataNode) segmentFlowTime.getDataNode()).setupFieldValueMapFrom(dataNode);
        SegmentFlowTime__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = SegmentFlowTime__ProtoDecoder.meta_end_offset;
        if (dataNode.contains(interfaceC21252217zR)) {
            segmentFlowTime.endOffset = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = SegmentFlowTime__ProtoDecoder.meta_start_offset;
        if (dataNode.contains(interfaceC21252217zR2)) {
            segmentFlowTime.startOffset = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = SegmentFlowTime__ProtoDecoder.meta_start_offset_flow_time;
        if (dataNode.contains(interfaceC21252217zR3)) {
            segmentFlowTime.startOffsetFlowTime = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        return segmentFlowTime;
    }
}
