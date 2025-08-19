package com.bytedance.android.live.profit.redpacket.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C21087817Xl;
import X.C21087917Xm;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LuckyBoxRushListResult__ProtoDecoder implements IProtoDecoder<C21087917Xm> {
    public static final C21087817Xl Companion;
    public static final InterfaceC21248117ym<C21087917Xm> META;
    public static final InterfaceC21252217zR meta_diamond_count;
    public static final InterfaceC21252217zR meta_expired;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_rushed_list;
    public static final InterfaceC21252217zR meta_succeed;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754645358937L;

    static {
        C21087817Xl c21087817Xl = new C21087817Xl();
        Companion = c21087817Xl;
        C21247917yk c21247917yk = new C21247917yk("text", 6, C260390A2g.LIZJ, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rushed_list", 7, new C1607280rop(new C21247617yh("webcast.api.luckybox.RushedListResponse.RushedData")), AFLambdaS341S0000000_43.get$arr$(39));
        meta_rushed_list = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("expired", 2, c260360A2d, null);
        meta_expired = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("diamond_count", 3, C0A2Z.LIZJ, null);
        meta_diamond_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("succeed", 1, c260360A2d, null);
        meta_succeed = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("image", 5, new C21247617yh("webcast.data.Image"), AFLambdaS341S0000000_43.get$arr$(38));
        meta_image = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4};
        LuckyBoxRushListResult__ProtoDecoder$Companion$META$1 luckyBoxRushListResult__ProtoDecoder$Companion$META$1 = new LuckyBoxRushListResult__ProtoDecoder$Companion$META$1(c21087817Xl);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.RushedListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C21087917Xm.class, c21247617yh, arrayList, luckyBoxRushListResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21087917Xm decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21087817Xl.LIZ(flexDataNode);
    }
}
