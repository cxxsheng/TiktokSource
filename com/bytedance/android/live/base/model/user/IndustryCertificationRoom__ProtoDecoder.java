package com.bytedance.android.live.base.model.user;

import X.C0AJW;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IndustryCertificationRoom__ProtoDecoder implements IProtoDecoder<IndustryCertificationRoom> {
    public static final C0AJW Companion;
    public static final InterfaceC21248117ym<IndustryCertificationRoom> META;
    public static final InterfaceC21252217zR meta_room_owner;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_room_owner$_anonymous_() {
        RoomOwner__ProtoDecoder.Companion.getClass();
        return RoomOwner__ProtoDecoder.META;
    }

    static {
        C0AJW c0ajw = new C0AJW();
        Companion = c0ajw;
        C21247917yk c21247917yk = new C21247917yk("room_owner", 1, new C21247617yh("webcast.data.IndustryCertificationRoom.RoomOwner"), new AObjectS15S0000000_5(15));
        meta_room_owner = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        IndustryCertificationRoom__ProtoDecoder$Companion$META$1 industryCertificationRoom__ProtoDecoder$Companion$META$1 = new IndustryCertificationRoom__ProtoDecoder$Companion$META$1(c0ajw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.IndustryCertificationRoom");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(IndustryCertificationRoom.class, c21247617yh, arrayList, industryCertificationRoom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public IndustryCertificationRoom decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJW.LIZ(flexDataNode);
    }
}
