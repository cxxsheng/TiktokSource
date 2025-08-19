package com.bytedance.android.live.profit.lottery;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ICheckUserRightResult extends FlexModel<ICheckUserRightResult> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getCandidateUserNum();

    List<ICandidateUser> getCandidateUsers();

    ILotteryGiftGuide getGiftGuide();

    boolean getHasWishGift();

    boolean getHitBlackList();

    ILotteryInfo getLotteryInfo();

    ILotteryUserCondition getUserCondition();

    ILotteryLuckyUser getUserLuckyInfo();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247817yj LJIIIZ;

        static {
            C21247917yk c21247917yk = new C21247917yk("user_condition", 1, new C21247617yh("webcast.data.LotteryUserCondition"), AFLambdaS341S0000000_43.get$arr$(28));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("lottery_info", 2, new C21247617yh("webcast.data.LotteryInfo"), AFLambdaS341S0000000_43.get$arr$(27));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("candidate_users", 3, new C1607280rop(new C21247617yh("webcast.data.CandidateUser")), AFLambdaS341S0000000_43.get$arr$(25));
            LIZLLL = c21247917yk3;
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("hit_black_list", 8, c260360A2d, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("candidate_user_num", 4, C0A2Z.LIZJ, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("user_lucky_info", 5, new C21247617yh("webcast.data.LotteryLuckyUser"), AFLambdaS341S0000000_43.get$arr$(29));
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("gift_guide", 6, new C21247617yh("webcast.data.LotteryGiftGuide"), AFLambdaS341S0000000_43.get$arr$(26));
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("has_wish_gift", 7, c260360A2d, null);
            LJIIIIZZ = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk7, c21247917yk2, c21247917yk3, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ICheckUserRightResultFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.lottery.CheckUserRightResult.Data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            LJIIIZ = new C21247817yj(ICheckUserRightResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
