package X;

import com.bytedance.android.livesdk.message.model.TrackReportMessage__ProtoDecoder;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2466309ek {
    public static InterfaceC21248117ym LIZIZ() {
        return TrackReportMessage__ProtoDecoder.META;
    }

    public static C2466409el LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C2466409el c2466409el = new C2466409el();
        TrackReportMessage__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = TrackReportMessage__ProtoDecoder.meta_event_type;
        if (dataNode.contains(interfaceC21252217zR)) {
            c2466409el.a = ((Integer) dataNode.get(interfaceC21252217zR)).intValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = TrackReportMessage__ProtoDecoder.meta_event_time;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c2466409el.b = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = TrackReportMessage__ProtoDecoder.meta_unique_id;
        if (dataNode.contains(interfaceC21252217zR3)) {
            c2466409el.c = (String) dataNode.get(interfaceC21252217zR3);
        }
        InterfaceC21252217zR interfaceC21252217zR4 = TrackReportMessage__ProtoDecoder.meta_open_room_id;
        if (dataNode.contains(interfaceC21252217zR4)) {
            c2466409el.d = (String) dataNode.get(interfaceC21252217zR4);
        }
        InterfaceC21252217zR interfaceC21252217zR5 = TrackReportMessage__ProtoDecoder.meta_biz_extra;
        if (dataNode.contains(interfaceC21252217zR5)) {
            c2466409el.e = (String) dataNode.get(interfaceC21252217zR5);
        }
        InterfaceC21252217zR interfaceC21252217zR6 = TrackReportMessage__ProtoDecoder.meta_common;
        if (dataNode.contains(interfaceC21252217zR6)) {
            c2466409el.baseMessage = (CommonMessageData) dataNode.get(interfaceC21252217zR6);
        }
        return c2466409el;
    }
}
