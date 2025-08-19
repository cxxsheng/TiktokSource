package com.bytedance.android.live.wallet.model;

import X.C1478990oTu;
import X.C1479000oTv;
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
public final class CJOrderInfo__ProtoDecoder implements IProtoDecoder<C1478990oTu> {
    public static final C1479000oTv Companion;
    public static final InterfaceC21248117ym<C1478990oTu> META;
    public static final InterfaceC21252217zR meta_order_id;
    public static final InterfaceC21252217zR meta_params;
    public static final InterfaceC21252217zR meta_pay_type;
    public final long __Kcp__timeStamp = 1754645337821L;

    static {
        C1479000oTv c1479000oTv = new C1479000oTv();
        Companion = c1479000oTv;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("order_id", 1, c260390A2g, null);
        meta_order_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pay_type", 3, c260390A2g, null);
        meta_pay_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("params", 2, c260390A2g, null);
        meta_params = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        CJOrderInfo__ProtoDecoder$Companion$META$1 cJOrderInfo__ProtoDecoder$Companion$META$1 = new CJOrderInfo__ProtoDecoder$Companion$META$1(c1479000oTv);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.DiamondBuyResult.DiamondBuyData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1478990oTu.class, c21247617yh, arrayList, cJOrderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1478990oTu decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1479000oTv.LIZ(flexDataNode);
    }
}
