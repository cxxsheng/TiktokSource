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
public interface CounterConfig extends FlexModel<CounterConfig> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<Long> getDurationChoices();

    LinkmicInfo getLinkmicInfo();

    List<CounterRule> getRules();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        static {
            C21247917yk c21247917yk = new C21247917yk("duration_choices", 1, new C1607280rop(C0A2Z.LIZJ), null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("rules", 2, new C1607280rop(new C21247617yh("webcast.open.api.CounterRule")), AFLambdaS341S0000000_43.get$arr$(49));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("linkmic_info", 3, new C21247617yh("webcast.open.api.LinkmicInfo"), AFLambdaS341S0000000_43.get$arr$(48));
            LIZLLL = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CounterConfigFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.open.api.CounterConfig");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            LJ = new C21247817yj(CounterConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
