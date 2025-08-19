package com.bytedance.android.live.wallet.model;

import X.C0A4V;
import X.C0A4W;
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
public final class WalletCouponDetailBean__ProtoDecoder implements IProtoDecoder<C0A4W> {
    public static final C0A4V Companion;
    public static final InterfaceC21248117ym<C0A4W> META;
    public static final InterfaceC21252217zR meta_discount;
    public static final InterfaceC21252217zR meta_product;
    public final long __Kcp__timeStamp = 1754645337821L;

    static {
        C0A4V c0a4v = new C0A4V();
        Companion = c0a4v;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("discount", 2, c260390A2g, null);
        meta_discount = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("product", 1, c260390A2g, null);
        meta_product = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        WalletCouponDetailBean__ProtoDecoder$Companion$META$1 walletCouponDetailBean__ProtoDecoder$Companion$META$1 = new WalletCouponDetailBean__ProtoDecoder$Companion$META$1(c0a4v);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.QueryOrderResult.CouponDetailData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0A4W.class, c21247617yh, arrayList, walletCouponDetailBean__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A4W decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A4V.LIZ(flexDataNode);
    }
}
