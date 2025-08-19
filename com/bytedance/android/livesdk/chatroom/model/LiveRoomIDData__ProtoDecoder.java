package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0AS1;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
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
public final class LiveRoomIDData__ProtoDecoder implements IProtoDecoder<LiveRoomIDData> {
    public static final C0AS1 Companion;
    public static final InterfaceC21248117ym<LiveRoomIDData> META;
    public static final InterfaceC21252217zR meta_open_room_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_room_id_str;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AS1 c0as1 = new C0AS1();
        Companion = c0as1;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id_str", 2, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_room_id_str = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 1, new C1607300ror(c0a2z, c0a2z), null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("open_room_id", 5000, new C1607300ror(c260390A2g, c0a2z), null);
        meta_open_room_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        LiveRoomIDData__ProtoDecoder$Companion$META$1 liveRoomIDData__ProtoDecoder$Companion$META$1 = new LiveRoomIDData__ProtoDecoder$Companion$META$1(c0as1);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.LiveRoomIDData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(LiveRoomIDData.class, c21247617yh, arrayList, liveRoomIDData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveRoomIDData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AS1.LIZ(flexDataNode);
    }
}
