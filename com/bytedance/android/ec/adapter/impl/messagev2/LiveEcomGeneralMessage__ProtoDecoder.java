package com.bytedance.android.ec.adapter.impl.messagev2;

import X.C0A2Y;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2493209j5;
import X.C2493309j6;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveEcomGeneralMessage__ProtoDecoder implements IProtoDecoder<C2493309j6> {
    public static final C2493209j5 Companion;
    public static final InterfaceC21248117ym<C2493309j6> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content_format;
    public static final InterfaceC21252217zR meta_content_type;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_logic_clock;
    public static final InterfaceC21252217zR meta_target_room_id;
    public static final InterfaceC21252217zR meta_trace_time_metric;
    public final long __Kcp__timeStamp = 1754560496236L;

    static {
        C2493209j5 c2493209j5 = new C2493209j5();
        Companion = c2493209j5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("content_type", 2, c260390A2g, null);
        meta_content_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("content_format", 3, c260390A2g, null);
        meta_content_format = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("logic_clock", 4, c0a2z, null);
        meta_logic_clock = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("target_room_id", 50, c0a2z, null);
        meta_target_room_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("trace_time_metric", 5, new C21247617yh("webcast.im.TraceTimeMetricV2"), AFLambdaS301S0000000_5.get$arr$(8));
        meta_trace_time_metric = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("data", 6, C0A2Y.LIZJ, null);
        meta_data = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(7));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk3};
        LiveEcomGeneralMessage__ProtoDecoder$Companion$META$1 liveEcomGeneralMessage__ProtoDecoder$Companion$META$1 = new LiveEcomGeneralMessage__ProtoDecoder$Companion$META$1(c2493209j5);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LiveEcomGeneralMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2493309j6.class, c21247617yh, arrayList, liveEcomGeneralMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2493309j6 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2493209j5.LIZ(flexDataNode);
    }
}
