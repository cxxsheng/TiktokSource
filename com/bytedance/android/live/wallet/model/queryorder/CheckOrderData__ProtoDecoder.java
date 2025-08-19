package com.bytedance.android.live.wallet.model.queryorder;

import X.C0A2Z;
import X.C19913212ox;
import X.C21172717mc;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class CheckOrderData__ProtoDecoder implements IProtoDecoder<C19913212ox> {
    public static final C21172717mc Companion;
    public static final InterfaceC21248117ym<C19913212ox> META;
    public static final InterfaceC21252217zR meta_money;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754645337821L;

    static {
        C21172717mc c21172717mc = new C21172717mc();
        Companion = c21172717mc;
        C21247917yk c21247917yk = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("money", 3, C0A2Z.LIZJ, null);
        meta_money = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        CheckOrderData__ProtoDecoder$Companion$META$1 checkOrderData__ProtoDecoder$Companion$META$1 = new CheckOrderData__ProtoDecoder$Companion$META$1(c21172717mc);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.QueryOrderResult.ChargeOrderData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C19913212ox.class, c21247617yh, arrayList, checkOrderData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C19913212ox decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21172717mc.LIZ(flexDataNode);
    }
}
