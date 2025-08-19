package X;

import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric;
import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260170A1k {
    public static TraceTimeMetric LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        TraceTimeMetric traceTimeMetric = new TraceTimeMetric();
        TraceTimeMetric__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TraceTimeMetric__ProtoDecoder.meta_op_timestamp;
        if (dataNode.contains(interfaceC21252217zR)) {
            traceTimeMetric.opTimestamp = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TraceTimeMetric__ProtoDecoder.meta_producer_duration;
        if (dataNode.contains(interfaceC21252217zR2)) {
            traceTimeMetric.producerDuration = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TraceTimeMetric__ProtoDecoder.meta_consumer_duration;
        if (dataNode.contains(interfaceC21252217zR3)) {
            traceTimeMetric.consumerDuration = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TraceTimeMetric__ProtoDecoder.meta_msg_send_timestamp;
        if (dataNode.contains(interfaceC21252217zR4)) {
            traceTimeMetric.msgSendTimestamp = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        return traceTimeMetric;
    }
}
