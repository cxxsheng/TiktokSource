package Y;

import X.C2182511ANa;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.main.BaseMainHelper;
import com.ss.android.ugc.aweme.main.MainPageFragment;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AObjectS334S0100000_46 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$3(AObjectS334S0100000_46 aObjectS334S0100000_46, Object obj) {
        return ((MainPageFragment) aObjectS334S0100000_46.l0).lambda$initBubbleGuideHelper$13((CallScope) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public AObjectS334S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS334S0100000_46 aObjectS334S0100000_46, Object obj) {
        BaseMainHelper baseMainHelper = (BaseMainHelper) aObjectS334S0100000_46.l0;
        CallScope callScope = (CallScope) obj;
        baseMainHelper.getClass();
        callScope.on(2, new AObjectS504S0100000_25(baseMainHelper, 3));
        return callScope.onDefault(new AObjectS49S0000000_46(5));
    }

    public static final Object invoke$2(AObjectS334S0100000_46 aObjectS334S0100000_46, Object obj) {
        BaseMainHelper baseMainHelper = (BaseMainHelper) aObjectS334S0100000_46.l0;
        CallScope callScope = (CallScope) obj;
        baseMainHelper.getClass();
        callScope.on(2, new AObjectS523S0100000_46(baseMainHelper, 1));
        callScope.on(5, new AObjectS523S0100000_46(baseMainHelper, 2));
        return callScope.onDefault(new AObjectS13S0000000_3(0));
    }

    public static final Object invoke$0(AObjectS334S0100000_46 aObjectS334S0100000_46, Object obj) {
        String key;
        C2182511ANa c2182511ANa = (C2182511ANa) aObjectS334S0100000_46.l0;
        EffectPointModel effectPointModel = c2182511ANa.LJJIL;
        long jLongValue = ((Float) obj).longValue();
        long jLJJJJI = c2182511ANa.LJJIFFI.LJJJJI();
        String key2 = null;
        if (effectPointModel != null) {
            key = effectPointModel.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "2")) {
            jLJJJJI += jLongValue * 2;
        } else {
            if (effectPointModel != null) {
                key2 = effectPointModel.getKey();
            }
            if (Intrinsics.areEqual(key2, "3")) {
                jLJJJJI = (jLJJJJI - jLongValue) + ((long) (jLongValue / 0.5f));
            }
        }
        return Long.valueOf(jLJJJJI);
    }
}
