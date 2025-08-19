package com.bytedance.android.live.profit.vote.transfer;

import X.C0A2Z;
import X.C0AQF;
import X.C0AQG;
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
public final class VoteModel__ProtoDecoder implements IProtoDecoder<C0AQG> {
    public static final C0AQF Companion;
    public static final InterfaceC21248117ym<C0AQG> META;
    public static final InterfaceC21252217zR meta_current_time;
    public static final InterfaceC21252217zR meta_finish_time;
    public static final InterfaceC21252217zR meta_results;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_user_count;
    public static final InterfaceC21252217zR meta_vote_id;
    public static final InterfaceC21252217zR meta_vote_type;
    public final long __Kcp__timeStamp = 1754645358937L;

    static {
        C0AQF c0aqf = new C0AQF();
        Companion = c0aqf;
        C21247917yk c21247917yk = new C21247917yk("vote_id", 1, C260390A2g.LIZJ, null);
        meta_vote_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("status", 5, c0a2z, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("finish_time", 3, c0a2z, null);
        meta_finish_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("current_time", 4, c0a2z, null);
        meta_current_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("results", 2, new C1607280rop(new C21247617yh("webcast.data.GiftVoteResult")), AFLambdaS301S0000000_5.get$arr$(676));
        meta_results = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("vote_type", 6, c0a2z, null);
        meta_vote_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("user_count", 7, c0a2z, null);
        meta_user_count = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk2};
        VoteModel__ProtoDecoder$Companion$META$1 voteModel__ProtoDecoder$Companion$META$1 = new VoteModel__ProtoDecoder$Companion$META$1(c0aqf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GetGiftVotesResponse.Vote");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C0AQG.class, c21247617yh, arrayList, voteModel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AQG decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQF.LIZ(flexDataNode);
    }
}
