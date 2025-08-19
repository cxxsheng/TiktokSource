package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03SP, reason: invalid class name */
/* loaded from: classes12.dex */
public abstract class C03SP implements C03SB {
    public abstract boolean LIZJ(int i);

    @Override // X.C03SB
    public final Object LIZIZ(Object value, OperatorConfig operatorConfig) {
        List<String> operatorValue;
        Object objFirstOrNull;
        Number numberLIZ;
        int iCompare;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
        Number numberLIZ2 = NumberOperationKt.LIZ(value);
        if (numberLIZ2 == null || (operatorValue = operatorConfig.getOperatorValue()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) operatorValue)) == null || (numberLIZ = NumberOperationKt.LIZ(objFirstOrNull)) == null) {
            return null;
        }
        if (numberLIZ2 instanceof Double) {
            iCompare = Double.compare(numberLIZ2.doubleValue(), numberLIZ.doubleValue());
        } else if (numberLIZ2 instanceof Float) {
            iCompare = Float.compare(numberLIZ2.floatValue(), numberLIZ.floatValue());
        } else if (numberLIZ2 instanceof Integer) {
            iCompare = Intrinsics.compare(numberLIZ2.intValue(), numberLIZ.intValue());
        } else if (numberLIZ2 instanceof Long) {
            iCompare = Intrinsics.compare(numberLIZ2.longValue(), numberLIZ.longValue());
        } else if (numberLIZ2 instanceof Short) {
            iCompare = Intrinsics.compare(numberLIZ2.intValue(), (int) numberLIZ.shortValue());
        } else if (numberLIZ2 instanceof Byte) {
            iCompare = Intrinsics.compare(numberLIZ2.intValue(), (int) numberLIZ.byteValue());
        } else {
            iCompare = 0;
        }
        if (!LIZJ(iCompare)) {
            return null;
        }
        return value;
    }

    @Override // X.C03SB
    public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
        return newValue;
    }
}
