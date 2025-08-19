package com.bytedance.android.gamecp.common.model.banner;

import X.C0A2Z;
import X.C1607280rop;
import X.C1IFV;
import X.C1IFW;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class RankRoundBanner__ProtoDecoder implements IProtoDecoder<C1IFW> {
    public static final C1IFV Companion;
    public static final InterfaceC21248117ym<C1IFW> META;
    public static final InterfaceC21252217zR meta_change_time;
    public static final InterfaceC21252217zR meta_rank_list;
    public final long __Kcp__timeStamp = 1754645375772L;

    static {
        C1IFV c1ifv = new C1IFV();
        Companion = c1ifv;
        C21247917yk c21247917yk = new C21247917yk("rank_list", 1, new C1607280rop(new C21247617yh("webcast.api.feed.RankRoundBanner.Item")), AFLambdaS350S0000000_52.get$arr$(3));
        meta_rank_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("change_time", 2, C0A2Z.LIZJ, null);
        meta_change_time = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        RankRoundBanner__ProtoDecoder$Companion$META$1 rankRoundBanner__ProtoDecoder$Companion$META$1 = new RankRoundBanner__ProtoDecoder$Companion$META$1(c1ifv);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.RankRoundBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1IFW.class, c21247617yh, arrayList, rankRoundBanner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1IFW decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFV.LIZ(flexDataNode);
    }
}
