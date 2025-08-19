package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1474060oLx;
import X.C1474070oLy;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenAppStartResponse__ProtoDecoder implements IProtoDecoder<C1474060oLx> {
    public static final C1474070oLy Companion;
    public static final InterfaceC21248117ym<C1474060oLx> META;
    public static final InterfaceC21252217zR meta_push_stream_type;
    public static final InterfaceC21252217zR meta_start_id;
    public static final InterfaceC21252217zR meta_stream_id;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1474070oLy c1474070oLy = new C1474070oLy();
        Companion = c1474070oLy;
        C21247917yk c21247917yk = new C21247917yk("push_stream_type", 2, C260330A2a.LIZJ, null);
        meta_push_stream_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("stream_id", 3, c260390A2g, null);
        meta_stream_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("start_id", 1, c260390A2g, null);
        meta_start_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        OpenAppStartResponse__ProtoDecoder$Companion$META$1 openAppStartResponse__ProtoDecoder$Companion$META$1 = new OpenAppStartResponse__ProtoDecoder$Companion$META$1(c1474070oLy);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.StartAppResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1474060oLx.class, c21247617yh, arrayList, openAppStartResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1474060oLx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1474070oLy.LIZ(flexDataNode);
    }
}
