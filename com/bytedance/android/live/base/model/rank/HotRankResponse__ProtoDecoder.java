package com.bytedance.android.live.base.model.rank;

import X.C0AN4;
import X.C0AN5;
import X.C1607280rop;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HotRankResponse__ProtoDecoder implements IProtoDecoder<C0AN5> {
    public static final C0AN4 Companion;
    public static final InterfaceC21248117ym<C0AN5> META;
    public static final InterfaceC21252217zR meta_ranks;
    public static final InterfaceC21252217zR meta_top_image_url;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AN4 c0an4 = new C0AN4();
        Companion = c0an4;
        C21247917yk c21247917yk = new C21247917yk("ranks", 1, new C1607280rop(new C21247617yh("webcast.api.ranklist.Rank")), AFLambdaS301S0000000_5.get$arr$(324));
        meta_ranks = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("top_image_url", 3, C260390A2g.LIZJ, null);
        meta_top_image_url = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        HotRankResponse__ProtoDecoder$Companion$META$1 hotRankResponse__ProtoDecoder$Companion$META$1 = new HotRankResponse__ProtoDecoder$Companion$META$1(c0an4);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.RanklistWebcastHotResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AN5.class, c21247617yh, arrayList, hotRankResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AN5 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AN4.LIZ(flexDataNode);
    }
}
