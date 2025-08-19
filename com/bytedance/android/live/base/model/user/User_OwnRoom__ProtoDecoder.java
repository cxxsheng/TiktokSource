package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0AGU;
import X.C0AGV;
import X.C1607280rop;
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

/* loaded from: classes51.dex */
public final class User_OwnRoom__ProtoDecoder implements IProtoDecoder<C0AGV> {
    public static final C0AGU Companion;
    public static final InterfaceC21248117ym<C0AGV> META;
    public static final InterfaceC21252217zR meta_room_ids;
    public static final InterfaceC21252217zR meta_room_ids_display;
    public static final InterfaceC21252217zR meta_room_ids_str;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGU c0agu = new C0AGU();
        Companion = c0agu;
        C21247917yk c21247917yk = new C21247917yk("room_ids_str", 2, new C1607280rop(C260390A2g.LIZJ), null);
        meta_room_ids_str = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_ids", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_room_ids = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_ids_display", 3, new C1607280rop(C260330A2a.LIZJ), null);
        meta_room_ids_display = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        User_OwnRoom__ProtoDecoder$Companion$META$1 user_OwnRoom__ProtoDecoder$Companion$META$1 = new User_OwnRoom__ProtoDecoder$Companion$META$1(c0agu);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.OwnRoom");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AGV.class, c21247617yh, arrayList, user_OwnRoom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AGV decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGU.LIZ(flexDataNode);
    }
}
