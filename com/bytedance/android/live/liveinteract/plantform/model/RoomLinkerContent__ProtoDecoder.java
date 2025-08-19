package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A2Z;
import X.C0APN;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomLinkerContent__ProtoDecoder implements IProtoDecoder<RoomLinkerContent> {
    public static final C0APN Companion;
    public static final InterfaceC21248117ym<RoomLinkerContent> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_anchor_open_id;
    public static final InterfaceC21252217zR meta_is_anchor_background;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_live_room_mode;
    public static final InterfaceC21252217zR meta_room_link_silence_status;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_linked_users$_anonymous_() {
        return C21247217yd.LIZJ(IAnchorLinkUserBridge.class);
    }

    static {
        C0APN c0apn = new C0APN();
        Companion = c0apn;
        C21247917yk c21247917yk = new C21247917yk("room_link_silence_status", 2, C260330A2a.LIZJ, null);
        meta_room_link_silence_status = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("is_anchor_background", 4, c0a2z, null);
        meta_is_anchor_background = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), new AObjectS15S0000000_5(89));
        meta_linked_users = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_open_id", 5000, C260390A2g.LIZJ, null);
        meta_anchor_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("live_room_mode", 6, c0a2z, null);
        meta_live_room_mode = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("version", 5, c0a2z, null);
        meta_version = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("anchor_id", 3, c0a2z, null);
        meta_anchor_id = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk4, c21247917yk5};
        RoomLinkerContent__ProtoDecoder$Companion$META$1 roomLinkerContent__ProtoDecoder$Companion$META$1 = new RoomLinkerContent__ProtoDecoder$Companion$META$1(c0apn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomLinkerContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(RoomLinkerContent.class, c21247617yh, arrayList, arrayList2, roomLinkerContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomLinkerContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APN.LIZ(flexDataNode);
    }
}
