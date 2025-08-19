package Y;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.profit.dress.DressModelWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes13.dex */
public class AObjectS113S0000000_19 implements Function1 {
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

    public AObjectS113S0000000_19(int i) {
        this.$t = i;
    }

    public static final /* bridge */ /* synthetic */ Object invoke$5(AObjectS113S0000000_19 aObjectS113S0000000_19, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS113S0000000_19 aObjectS113S0000000_19, Object obj) {
        Map list = (Map) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(MapsKt___MapsKt.asSequence(list), new AObjectS113S0000000_19(1))));
    }

    public static final Object invoke$2(AObjectS113S0000000_19 aObjectS113S0000000_19, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS28S0000000_19(4));
        return callScope.onDefault(new AObjectS28S0000000_19(5));
    }

    public static final Object invoke$3(AObjectS113S0000000_19 aObjectS113S0000000_19, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS28S0000000_19(2));
        return callScope.onDefault(new AObjectS28S0000000_19(3));
    }

    public static final Object invoke$4(AObjectS113S0000000_19 aObjectS113S0000000_19, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS28S0000000_19(6));
        callScope.on(2, new AObjectS28S0000000_19(7));
        return callScope.onDefault(new AObjectS28S0000000_19(1));
    }

    public static final Object invoke$1(AObjectS113S0000000_19 aObjectS113S0000000_19, Object obj) {
        Object objCreateFailure;
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), "__", false, 2, null)) {
            return null;
        }
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            Object value2 = entry.getValue();
            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bytes = (byte[]) value2;
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new DressModelWrapper(bytes);
        }
        if (!(value instanceof String)) {
            return null;
        }
        Object value3 = entry.getValue();
        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.String");
        String jsonStr = (String) value3;
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            objCreateFailure = (DressModelWrapper) GsonHelper.get().fromJson(jsonStr, DressModelWrapper.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.dre1.dre2", "cre16dremodwra1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
