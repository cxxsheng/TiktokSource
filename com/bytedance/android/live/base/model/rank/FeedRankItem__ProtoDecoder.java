package com.bytedance.android.live.base.model.rank;

import X.C0A2Z;
import X.C0ANS;
import X.C0ANT;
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
public final class FeedRankItem__ProtoDecoder implements IProtoDecoder<C0ANT> {
    public static final C0ANS Companion;
    public static final InterfaceC21248117ym<C0ANT> META;
    public static final InterfaceC21252217zR meta_gap_description;
    public static final InterfaceC21252217zR meta_label;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_raw_ad_data;
    public static final InterfaceC21252217zR meta_room;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANS c0ans = new C0ANS();
        Companion = c0ans;
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(323));
        meta_user = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("score", 2, c0a2z, null);
        meta_score = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rank", 3, c0a2z, null);
        meta_rank = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("gap_description", 4, c260390A2g, null);
        meta_gap_description = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("raw_ad_data", 5, c260390A2g, null);
        meta_raw_ad_data = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room", 20, new C21247617yh("webcast.api.ranklist.Rank.SimpleRoom"), AFLambdaS301S0000000_5.get$arr$(322));
        meta_room = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("label", 21, c260390A2g, null);
        meta_label = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk, c21247917yk6};
        FeedRankItem__ProtoDecoder$Companion$META$1 feedRankItem__ProtoDecoder$Companion$META$1 = new FeedRankItem__ProtoDecoder$Companion$META$1(c0ans);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.Rank");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C0ANT.class, c21247617yh, arrayList, feedRankItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANT decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANS.LIZ(flexDataNode);
    }
}
