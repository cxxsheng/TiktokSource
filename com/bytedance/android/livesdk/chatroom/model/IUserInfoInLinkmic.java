package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IUserInfoInLinkmic extends FlexModel<IUserInfoInLinkmic> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAddFanTicketStr();

    Long getAddFollowersCount();

    Long getContributorCount();

    List<IBaseUser> getContributors();

    Long getFirstSendGiftContributorCount();

    Long getLinkDuration();

    Long getScoreMoreThan();

    String getTextInfo();

    void setAddFanTicketStr(String str);

    void setAddFollowersCount(Long l);

    void setContributorCount(Long l);

    void setContributors(List<? extends IBaseUser> list);

    void setFirstSendGiftContributorCount(Long l);

    void setLinkDuration(Long l);

    void setScoreMoreThan(Long l);

    void setTextInfo(String str);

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
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("add_followers_count", 1, c0a2z, null);
            LIZIZ = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("add_fan_ticket_str", 2, c260390A2g, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("score_more_than", 3, c0a2z, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("contributor_count", 4, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("contributors", 5, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(807));
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("link_duration", 6, c0a2z, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("text_info", 7, c260390A2g, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("first_send_gift_contributor_count", 8, c0a2z, null);
            LJIIIIZZ = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IUserInfoInLinkmicFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.UserInfoInLinkmic");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            LJIIIZ = new C21247817yj(IUserInfoInLinkmicFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
