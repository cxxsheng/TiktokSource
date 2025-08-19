package com.bytedance.android.live.base.model.banner;

import X.C0A2Z;
import X.C0AH1;
import X.C0AH2;
import X.C1607280rop;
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
public final class RankRoundBanner__ProtoDecoder implements IProtoDecoder<C0AH2> {
    public static final C0AH1 Companion;
    public static final InterfaceC21248117ym<C0AH2> META;
    public static final InterfaceC21252217zR meta_change_time;
    public static final InterfaceC21252217zR meta_rank_list;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH1 c0ah1 = new C0AH1();
        Companion = c0ah1;
        C21247917yk c21247917yk = new C21247917yk("rank_list", 1, new C1607280rop(new C21247617yh("webcast.api.feed.RankRoundBanner.Item")), AFLambdaS301S0000000_5.get$arr$(180));
        meta_rank_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("change_time", 2, C0A2Z.LIZJ, null);
        meta_change_time = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        RankRoundBanner__ProtoDecoder$Companion$META$1 rankRoundBanner__ProtoDecoder$Companion$META$1 = new RankRoundBanner__ProtoDecoder$Companion$META$1(c0ah1);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.RankRoundBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AH2.class, c21247617yh, arrayList, rankRoundBanner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AH2 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH1.LIZ(flexDataNode);
    }
}
