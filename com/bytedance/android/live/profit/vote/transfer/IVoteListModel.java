package com.bytedance.android.live.profit.vote.transfer;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.profit.vote.model.IVoteModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IVoteListModel extends FlexModel<IVoteListModel> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getMVoteType();

    List<IVoteModel> getMVotes();

    void setMVoteType(long j);

    void setMVotes(List<? extends IVoteModel> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247817yj LIZLLL;

        static {
            C21247917yk c21247917yk = new C21247917yk("votes", 1, new C1607280rop(new C21247617yh("webcast.api.gift.GetGiftVotesResponse.Vote")), AFLambdaS330S0000000_32.get$arr$(24));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("vote_type", 2, C0A2Z.LIZJ, null);
            LIZJ = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IVoteListModelFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GetGiftVotesResponse.Data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            LIZLLL = new C21247817yj(IVoteListModelFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
