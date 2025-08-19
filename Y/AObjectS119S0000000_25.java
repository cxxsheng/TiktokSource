package Y;

import X.C1097040eXr;
import X.C1148780ftJ;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.CallScope;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AObjectS119S0000000_25 implements Function1 {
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
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS119S0000000_25(int i) {
        this.$t = i;
    }

    public static final /* bridge */ /* synthetic */ Object invoke$3(AObjectS119S0000000_25 aObjectS119S0000000_25, Object obj) {
        return null;
    }

    public static final Object invoke$0(AObjectS119S0000000_25 aObjectS119S0000000_25, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$1(AObjectS119S0000000_25 aObjectS119S0000000_25, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS154S0000000_25(1));
        return callScope.onDefault(new ARunnableS154S0000000_25(2));
    }

    public static final Object invoke$2(AObjectS119S0000000_25 aObjectS119S0000000_25, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS159S0000000_33(1));
        return callScope.onDefault(new ARunnableS154S0000000_25(2));
    }

    public static final Object invoke$5(AObjectS119S0000000_25 aObjectS119S0000000_25, Object obj) {
        C1148780ftJ.LIZLLL("loadExchangeInfo", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", ((Throwable) obj).toString())), IRoom.class);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS119S0000000_25 aObjectS119S0000000_25, Object obj) {
        C1097040eXr it = (C1097040eXr) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position ");
        sb.append(it.LIZ);
        sb.append(": '");
        sb.append(it.LIZIZ.invoke());
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }
}
