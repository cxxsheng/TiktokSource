package X;

import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2569909vS {
    public static TraceTimeMetricV2 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TraceTimeMetricV2 traceTimeMetricV2 = new TraceTimeMetricV2();
        TraceTimeMetricV2__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TraceTimeMetricV2__ProtoDecoder.meta_op_timestamp;
        if (dataNode.contains(interfaceC21252217zR)) {
            traceTimeMetricV2.opTimestamp = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TraceTimeMetricV2__ProtoDecoder.meta_producer_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            traceTimeMetricV2.producerDuration = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TraceTimeMetricV2__ProtoDecoder.meta_consumer_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            traceTimeMetricV2.consumerDuration = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TraceTimeMetricV2__ProtoDecoder.meta_msg_send_timestamp;
        if (dataNode.contains(interfaceC21252217zR4)) {
            traceTimeMetricV2.msgSendTimestamp = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        return traceTimeMetricV2;
    }
}
