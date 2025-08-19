package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1475760oOh;
import X.C1475770oOi;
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
public final class PayDiamondsResponse__ProtoDecoder implements IProtoDecoder<C1475760oOh> {
    public static final C1475770oOi Companion;
    public static final InterfaceC21248117ym<C1475760oOh> META;
    public static final InterfaceC21252217zR meta_order_id;
    public static final InterfaceC21252217zR meta_order_status;
    public final long __Kcp__timeStamp = 1754645414176L;

    static {
        C1475770oOi c1475770oOi = new C1475770oOi();
        Companion = c1475770oOi;
        C21247917yk c21247917yk = new C21247917yk("order_id", 1, C260390A2g.LIZJ, null);
        meta_order_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("order_status", 2, C260330A2a.LIZJ, null);
        meta_order_status = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PayDiamondsResponse__ProtoDecoder$Companion$META$1 payDiamondsResponse__ProtoDecoder$Companion$META$1 = new PayDiamondsResponse__ProtoDecoder$Companion$META$1(c1475770oOi);
        C21247617yh c21247617yh = new C21247617yh("webcast.open.api.PayDiamondsResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1475760oOh.class, c21247617yh, arrayList, payDiamondsResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1475760oOh decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1475770oOi.LIZ(flexDataNode);
    }
}
