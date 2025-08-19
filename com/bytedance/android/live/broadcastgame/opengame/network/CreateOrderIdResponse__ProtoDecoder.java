package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1475660oOX;
import X.C1475700oOb;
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

/* loaded from: classes25.dex */
public final class CreateOrderIdResponse__ProtoDecoder implements IProtoDecoder<C1475700oOb> {
    public static final C1475660oOX Companion;
    public static final InterfaceC21248117ym<C1475700oOb> META;
    public static final InterfaceC21252217zR meta_order_id;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475660oOX c1475660oOX = new C1475660oOX();
        Companion = c1475660oOX;
        C21247917yk c21247917yk = new C21247917yk("order_id", 1, C260390A2g.LIZJ, null);
        meta_order_id = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        CreateOrderIdResponse__ProtoDecoder$Companion$META$1 createOrderIdResponse__ProtoDecoder$Companion$META$1 = new CreateOrderIdResponse__ProtoDecoder$Companion$META$1(c1475660oOX);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.CreateOrderIDResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1475700oOb.class, c21247617yh, arrayList, createOrderIdResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475700oOb decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475660oOX.LIZ(flexDataNode);
    }
}
