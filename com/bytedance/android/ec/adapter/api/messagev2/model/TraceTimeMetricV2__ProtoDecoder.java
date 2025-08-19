package com.bytedance.android.ec.adapter.api.messagev2.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2569909vS;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TraceTimeMetricV2__ProtoDecoder implements IProtoDecoder<TraceTimeMetricV2> {
    public static final C2569909vS Companion;
    public static final InterfaceC21248117ym<TraceTimeMetricV2> META;
    public static final InterfaceC21252217zR meta_consumer_duration;
    public static final InterfaceC21252217zR meta_msg_send_timestamp;
    public static final InterfaceC21252217zR meta_op_timestamp;
    public static final InterfaceC21252217zR meta_producer_duration;
    public final long __Kcp__timeStamp = 1754307777814L;

    static {
        C2569909vS c2569909vS = new C2569909vS();
        Companion = c2569909vS;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("op_timestamp", 1, c0a2z, null);
        meta_op_timestamp = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("producer_duration", 2, c0a2z, null);
        meta_producer_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("consumer_duration", 3, c0a2z, null);
        meta_consumer_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("msg_send_timestamp", 4, c0a2z, null);
        meta_msg_send_timestamp = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4};
        TraceTimeMetricV2__ProtoDecoder$Companion$META$1 traceTimeMetricV2__ProtoDecoder$Companion$META$1 = new TraceTimeMetricV2__ProtoDecoder$Companion$META$1(c2569909vS);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TraceTimeMetricV2");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(TraceTimeMetricV2.class, c21247617yh, arrayList, traceTimeMetricV2__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TraceTimeMetricV2 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2569909vS.LIZ(flexDataNode);
    }
}
