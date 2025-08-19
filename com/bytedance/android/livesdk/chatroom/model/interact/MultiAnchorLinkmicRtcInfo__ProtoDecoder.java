package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AJ0;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiAnchorLinkmicRtcInfo__ProtoDecoder implements IProtoDecoder<MultiAnchorLinkmicRtcInfo> {
    public static final C0AJ0 Companion;
    public static final InterfaceC21248117ym<MultiAnchorLinkmicRtcInfo> META;
    public static final InterfaceC21252217zR meta_push_stream_mode_rtc_map;
    public static final InterfaceC21252217zR meta_rtc_info_map;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AJ0 c0aj0 = new C0AJ0();
        Companion = c0aj0;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("push_stream_mode_rtc_map", 2, new C1607300ror(c0a2z, c260390A2g), null);
        meta_push_stream_mode_rtc_map = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtc_info_map", 1, new C1607300ror(c0a2z, c260390A2g), null);
        meta_rtc_info_map = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        MultiAnchorLinkmicRtcInfo__ProtoDecoder$Companion$META$1 multiAnchorLinkmicRtcInfo__ProtoDecoder$Companion$META$1 = new MultiAnchorLinkmicRtcInfo__ProtoDecoder$Companion$META$1(c0aj0);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiAnchorLinkmicRtcInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MultiAnchorLinkmicRtcInfo.class, c21247617yh, arrayList, arrayList2, multiAnchorLinkmicRtcInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiAnchorLinkmicRtcInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJ0.LIZ(flexDataNode);
    }
}
