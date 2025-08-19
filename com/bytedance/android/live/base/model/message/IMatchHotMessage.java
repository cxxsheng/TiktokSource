package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IMatchHotMessage extends FlexModel<IMatchHotMessage>, ILiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getContent();

    long getCount();

    int getGroup();

    long getIconIndex();

    int getMsgType();

    long getSequenceId();

    long getTriggerTimestamp();

    void setContent(String str);

    void setCount(long j);

    void setGroup(int i);

    void setIconIndex(long j);

    void setMsgType(int i);

    void setSequenceId(long j);

    void setTriggerTimestamp(long j);

    /* loaded from: classes51.dex */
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

        public static C21247817yj LIZ() {
            return LJIIIZ;
        }

        static {
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("msg_type", 2, c260330A2a, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
            LIZJ = c21247917yk2;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("count", 4, c0a2z, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("sequence_id", 5, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("group", 6, c260330A2a, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("IconIndex", 7, c0a2z, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("TriggerTimestamp", 8, c0a2z, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(270));
            LJIIIIZZ = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk, c21247917yk7, c21247917yk2, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMatchHotMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.MatchHotMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            LJIIIZ = new C21247817yj(IMatchHotMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
