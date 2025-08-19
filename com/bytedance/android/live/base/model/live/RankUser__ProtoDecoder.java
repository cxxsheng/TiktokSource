package com.bytedance.android.live.base.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C264130AGq;
import X.C264140AGr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RankUser__ProtoDecoder implements IProtoDecoder<C264140AGr> {
    public static final C264130AGq Companion;
    public static final InterfaceC21248117ym<C264140AGr> META;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_user_avatar;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264130AGq c264130AGq = new C264130AGq();
        Companion = c264130AGq;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 3, c0a2z, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rank", 4, c0a2z, null);
        meta_rank = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_avatar", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(233));
        meta_user_avatar = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("score", 2, c0a2z, null);
        meta_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk2};
        RankUser__ProtoDecoder$Companion$META$1 rankUser__ProtoDecoder$Companion$META$1 = new RankUser__ProtoDecoder$Companion$META$1(c264130AGq);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.RankRoundBanner.Item.Rank");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C264140AGr.class, c21247617yh, arrayList, rankUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264140AGr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264130AGq.LIZ(flexDataNode);
    }
}
