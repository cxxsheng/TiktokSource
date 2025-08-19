package com.bytedance.android.gamecp.common.model.live;

import X.C1607280rop;
import X.C1IFT;
import X.C1IFU;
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
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class Ranking__ProtoDecoder implements IProtoDecoder<C1IFU> {
    public static final C1IFT Companion;
    public static final InterfaceC21248117ym<C1IFU> META;
    public static final InterfaceC21252217zR meta_background;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_list;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_url;
    public final long __Kcp__timeStamp = 1754645375772L;

    static {
        C1IFT c1ift = new C1IFT();
        Companion = c1ift;
        C21247917yk c21247917yk = new C21247917yk("background", 5, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(9));
        meta_background = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("url", 1, c260390A2g, null);
        meta_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("name", 3, c260390A2g, null);
        meta_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(10));
        meta_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("list", 2, new C1607280rop(new C21247617yh("webcast.api.feed.RankRoundBanner.Item.Rank")), AFLambdaS350S0000000_52.get$arr$(11));
        meta_list = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2};
        Ranking__ProtoDecoder$Companion$META$1 ranking__ProtoDecoder$Companion$META$1 = new Ranking__ProtoDecoder$Companion$META$1(c1ift);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.RankRoundBanner.Item");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C1IFU.class, c21247617yh, arrayList, ranking__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1IFU decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFT.LIZ(flexDataNode);
    }
}
