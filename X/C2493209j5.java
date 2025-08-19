package X;

import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import com.bytedance.android.ec.adapter.impl.messagev2.LiveEcomGeneralMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09j5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2493209j5 {
    public static C2493309j6 LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2493309j6 c2493309j6 = new C2493309j6();
        LiveEcomGeneralMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LiveEcomGeneralMessage__ProtoDecoder.meta_content_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2493309j6.a = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LiveEcomGeneralMessage__ProtoDecoder.meta_content_format;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2493309j6.b = (String) dataNode.get(interfaceC21252217zR2);
        }
        InterfaceC21252217zR interfaceC21252217zR3 = LiveEcomGeneralMessage__ProtoDecoder.meta_logic_clock;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2493309j6.c = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = LiveEcomGeneralMessage__ProtoDecoder.meta_target_room_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2493309j6.d = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = LiveEcomGeneralMessage__ProtoDecoder.meta_trace_time_metric;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2493309j6.e = (TraceTimeMetricV2) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = LiveEcomGeneralMessage__ProtoDecoder.meta_data;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2493309j6.f = (byte[]) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = LiveEcomGeneralMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR7)) {
            c2493309j6.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR7);
        }
        return c2493309j6;
    }
}
