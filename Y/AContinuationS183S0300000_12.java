package Y;

import X.C0KNN;
import X.C1200300hEP;
import X.C1201480hGJ;
import X.C520900KOf;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.aha.util.Coordinate;
import java.text.NumberFormat;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AContinuationS183S0300000_12 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: Type inference failed for: r0v3, types: [TContinuationResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [TContinuationResult, java.lang.Object] */
    @Override // bolts.Continuation
    public final TContinuationResult then(Task<Pair<? extends String, ? extends double[]>> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS183S0300000_12 aContinuationS183S0300000_12, Task task) {
        Intrinsics.checkNotNull(task);
        Pair pair = (Pair) task.getResult();
        if (pair != null) {
            Object first = pair.getFirst();
            if (first != null) {
                ((ArrayList) aContinuationS183S0300000_12.l1).set(1, first);
            }
            double[] dArr = (double[]) pair.getSecond();
            if (dArr != null) {
                double[] dArrWgs84ToGcj02 = Coordinate.INSTANCE.wgs84ToGcj02(ArraysKt___ArraysKt.last(dArr), ArraysKt___ArraysKt.first(dArr));
                NumberFormat numberInstance = NumberFormat.getNumberInstance();
                numberInstance.setMaximumFractionDigits(6);
                numberInstance.setMinimumFractionDigits(6);
                C0KNN c0knn = (C0KNN) aContinuationS183S0300000_12.l2;
                String str = numberInstance.format(ArraysKt___ArraysKt.last(dArrWgs84ToGcj02));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                c0knn.LIZLLL = Double.valueOf(Double.parseDouble(str));
                C0KNN c0knn2 = (C0KNN) aContinuationS183S0300000_12.l2;
                String str2 = numberInstance.format(ArraysKt___ArraysKt.first(dArrWgs84ToGcj02));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                c0knn2.LJ = Double.valueOf(Double.parseDouble(str2));
            }
        }
        ((C520900KOf) aContinuationS183S0300000_12.l0).LIZLLL((ArrayList) aContinuationS183S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS183S0300000_12 aContinuationS183S0300000_12, Task task) {
        Integer numLIZIZ;
        System.currentTimeMillis();
        if (task.isFaulted()) {
            ((C1200300hEP) aContinuationS183S0300000_12.l0).LIZLLL.setValue(Boolean.TRUE);
            Function2 function2 = (Function2) aContinuationS183S0300000_12.l1;
            if (function2 != null) {
                function2.invoke(null, 1);
            }
        } else if (task.isCancelled()) {
            Function2 function22 = (Function2) aContinuationS183S0300000_12.l1;
            if (function22 != null) {
                function22.invoke(null, 3);
                return task;
            }
        } else {
            ((C1200300hEP) aContinuationS183S0300000_12.l0).LIZJ = (C1201480hGJ) task.getResult();
            C1201480hGJ c1201480hGJ = ((C1200300hEP) aContinuationS183S0300000_12.l0).LIZJ;
            if (c1201480hGJ != null && (numLIZIZ = c1201480hGJ.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
                if (task.isCompleted()) {
                    ((Function1) aContinuationS183S0300000_12.l2).invoke(task.getResult());
                    return task;
                }
            } else {
                ((C1200300hEP) aContinuationS183S0300000_12.l0).LIZLLL.setValue(Boolean.TRUE);
                Function2 function23 = (Function2) aContinuationS183S0300000_12.l1;
                if (function23 != null) {
                    function23.invoke(((C1200300hEP) aContinuationS183S0300000_12.l0).LIZJ, 2);
                    return task;
                }
            }
        }
        return task;
    }

    public AContinuationS183S0300000_12(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
