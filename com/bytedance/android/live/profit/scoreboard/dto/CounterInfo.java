package com.bytedance.android.live.profit.scoreboard.dto;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public interface CounterInfo extends FlexModel<CounterInfo> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getActualFinishTime();

    long getCounterId();

    long getExpectFinishTime();

    List<CounterPlayer> getPlayers();

    CounterRule getRule();

    long getStartTime();

    List<CounterContributor> getTopContributors();

    long getUpdateTime();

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
            C21247917yk c21247917yk = new C21247917yk("counter_id", 1, c0a2z, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("players", 2, new C1607280rop(new C21247617yh("webcast.open.api.CounterPlayer")), AFLambdaS341S0000000_43.get$arr$(50));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("start_time", 3, c0a2z, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("expect_finish_time", 4, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("actual_finish_time", 5, c0a2z, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("rule", 6, new C21247617yh("webcast.open.api.CounterRule"), AFLambdaS341S0000000_43.get$arr$(51));
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("top_contributors", 7, new C1607280rop(new C21247617yh("webcast.open.api.CounterContributor")), AFLambdaS341S0000000_43.get$arr$(52));
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("update_time", 8, c0a2z, null);
            LJIIIIZZ = c21247917yk8;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk8, c21247917yk5, c21247917yk4, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CounterInfoFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.open.api.CounterInfo");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 8);
            LJIIIZ = new C21247817yj(CounterInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
