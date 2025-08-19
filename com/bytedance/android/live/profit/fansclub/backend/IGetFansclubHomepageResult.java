package com.bytedance.android.live.profit.fansclub.backend;

import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IGetFansclubHomepageResult extends FlexModel<IGetFansclubHomepageResult> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IFansclubInfoHomePage getClubInfo();

    Map<String, String> getExtra();

    IGroupLiveInfo getGroupLiveInfo();

    IGuardInfo getGuardInfo();

    IFansclubParticipateIncentive getParticipateIncentive();

    IUserFansclubInfoHomePage getUserInfo();

    Boolean isGroupLive();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247817yj LJIIIIZZ;

        static {
            C21247917yk c21247917yk = new C21247917yk("club_info", 1, new C21247617yh("webcast.api.fansclub.GetFansclubHomepageResult.Data.FansclubInfoHomePage"), AFLambdaS341S0000000_43.get$arr$(12));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("user_info", 2, new C21247617yh("webcast.api.fansclub.GetFansclubHomepageResult.Data.UserFansclubInfoHomePage"), AFLambdaS341S0000000_43.get$arr$(16));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("participate_incentive", 3, new C21247617yh("webcast.data.FansclubParticipateIncentive"), AFLambdaS341S0000000_43.get$arr$(15));
            LIZLLL = c21247917yk3;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, new C1607300ror(c260390A2g, c260390A2g), null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("guard_info", 7, new C21247617yh("webcast.data.GuardInfo"), AFLambdaS341S0000000_43.get$arr$(14));
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("is_group_live", 11, C260360A2d.LIZJ, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("group_live_info", 12, new C21247617yh("webcast.api.fansclub.GetFansclubHomepageResult.Data.GroupLiveInfo"), AFLambdaS341S0000000_43.get$arr$(13));
            LJII = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk7};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGetFansclubHomepageResultFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.fansclub.GetFansclubHomepageResult.Data");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            LJIIIIZZ = new C21247817yj(IGetFansclubHomepageResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
