package com.bytedance.android.livesdk.chatroom.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface LinkerPrepareInviteContent extends FlexModel<LinkerPrepareInviteContent> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IText getContent();

    long getFromRoomId();

    IBaseUser getInvitorUser();

    String getSource();

    String getSubtitle();

    String get_fromOpenId();

    long get_fromUserId();

    String get_toOpenId();

    long get_toUserId();

    void setContent(IText iText);

    void setFromRoomId(long j);

    void setInvitorUser(IBaseUser iBaseUser);

    void setSource(String str);

    void setSubtitle(String str);

    void set_fromOpenId(String str);

    void set_fromUserId(long j);

    void set_toOpenId(String str);

    void set_toUserId(long j);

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
        public static final C21247917yk LJIIIZ;
        public static final C21247817yj LJIIJ;

        public static C21247817yj LIZ() {
            return LJIIJ;
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("from_room_id", 2, c0a2z, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("invitor_user", 4, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(824));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 5, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(823));
            LIZLLL = c21247917yk3;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("source", 6, c260390A2g, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("sub_title", 7, c260390A2g, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("from_user_id", 1, c0a2z, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("to_user_id", 3, c0a2z, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("to_open_id", 5001, c260390A2g, null);
            LJIIIZ = c21247917yk9;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk8, c21247917yk9, c21247917yk7, c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk6};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerPrepareInviteContentFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerPrepareInviteContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 9);
            LJIIJ = new C21247817yj(LinkerPrepareInviteContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
