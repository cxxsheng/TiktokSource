package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C266830ARa;
import X.C266840ARb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TempStateAreaResponse__ProtoDecoder implements IProtoDecoder<C266830ARa> {
    public static final C266840ARb Companion;
    public static final InterfaceC21248117ym<C266830ARa> META;
    public static final InterfaceC21252217zR meta_elems;
    public static final InterfaceC21252217zR meta_max_show_count;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C266840ARb c266840ARb = new C266840ARb();
        Companion = c266840ARb;
        C21247917yk c21247917yk = new C21247917yk("elems", 1, new C1607280rop(new C21247617yh("webcast.api.room.TempStateAreaResponse.Elem")), AFLambdaS301S0000000_5.get$arr$(853));
        meta_elems = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("max_show_count", 2, C0A2Z.LIZJ, null);
        meta_max_show_count = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        TempStateAreaResponse__ProtoDecoder$Companion$META$1 tempStateAreaResponse__ProtoDecoder$Companion$META$1 = new TempStateAreaResponse__ProtoDecoder$Companion$META$1(c266840ARb);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.TempStateAreaResponse.TempStateAreaData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C266830ARa.class, c21247617yh, arrayList, tempStateAreaResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266830ARa decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266840ARb.LIZ(flexDataNode);
    }
}
