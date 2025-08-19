package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C0ARZ;
import X.C1871007Ej;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TempStateAreaResponse_Elem__ProtoDecoder implements IProtoDecoder<C1871007Ej> {
    public static final C0ARZ Companion;
    public static final InterfaceC21248117ym<C1871007Ej> META;
    public static final InterfaceC21252217zR meta_elem_id;
    public static final InterfaceC21252217zR meta_elem_type;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_resource;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARZ c0arz = new C0ARZ();
        Companion = c0arz;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_id", 3, c0a2z, null);
        meta_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("elem_type", 1, c0a2z, null);
        meta_elem_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("elem_id", 2, c0a2z, null);
        meta_elem_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("resource", 4, new C21247617yh("webcast.api.room.TempStateAreaResponse.Resource"), AFLambdaS301S0000000_5.get$arr$(852));
        meta_resource = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        TempStateAreaResponse_Elem__ProtoDecoder$Companion$META$1 tempStateAreaResponse_Elem__ProtoDecoder$Companion$META$1 = new TempStateAreaResponse_Elem__ProtoDecoder$Companion$META$1(c0arz);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.TempStateAreaResponse.Elem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1871007Ej.class, c21247617yh, arrayList, tempStateAreaResponse_Elem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1871007Ej decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARZ.LIZ(flexDataNode);
    }
}
