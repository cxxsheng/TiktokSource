package Y;

import X.C1139804Rd;
import X.C271440Adf;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AObjectS116S0000000_22 implements Function1 {
    public final int $t;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public AObjectS116S0000000_22(int i) {
        this.$t = i;
    }

    public static final Object invoke$3(AObjectS116S0000000_22 aObjectS116S0000000_22, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS116S0000000_22 aObjectS116S0000000_22, Object obj) {
        RxBus.LIZJ().LIZ(new C1139804Rd(1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS116S0000000_22 aObjectS116S0000000_22, Object obj) {
        Class it = (Class) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Field[] declaredFields = it.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        return ArraysKt___ArraysKt.asSequence(declaredFields);
    }

    public static final Object invoke$1(AObjectS116S0000000_22 aObjectS116S0000000_22, Object obj) {
        CallScope callScope = (CallScope) obj;
        int i = C271440Adf.J5;
        callScope.on(2, new AObjectS30S0000000_22(2));
        return callScope.onDefault(new AObjectS30S0000000_22(3));
    }

    public static final Object invoke$2(AObjectS116S0000000_22 aObjectS116S0000000_22, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS30S0000000_22(4));
        return callScope.onDefault(new AObjectS30S0000000_22(5));
    }
}
