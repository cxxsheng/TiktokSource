package com.bytedance.android.live.openplatform.impl.openapi.api.response;

import X.C1475460oOD;
import X.C1475470oOE;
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
public final class OpenRoomInfoResponse_RoomInfo__ProtoDecoder implements IProtoDecoder<C1475460oOD> {
    public static final C1475470oOE Companion;
    public static final InterfaceC21248117ym<C1475460oOD> META;
    public static final InterfaceC21252217zR meta_live_duration;
    public static final InterfaceC21252217zR meta_room_id;
    public final long __Kcp__timeStamp = 1754645414077L;

    static {
        C1475470oOE c1475470oOE = new C1475470oOE();
        Companion = c1475470oOE;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, C260390A2g.LIZJ, null);
        meta_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_duration", 2, C260330A2a.LIZJ, null);
        meta_live_duration = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        OpenRoomInfoResponse_RoomInfo__ProtoDecoder$Companion$META$1 openRoomInfoResponse_RoomInfo__ProtoDecoder$Companion$META$1 = new OpenRoomInfoResponse_RoomInfo__ProtoDecoder$Companion$META$1(c1475470oOE);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.GetRoomInfoResponse.Data.RoomInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1475460oOD.class, c21247617yh, arrayList, openRoomInfoResponse_RoomInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475460oOD decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475470oOE.LIZ(flexDataNode);
    }
}
