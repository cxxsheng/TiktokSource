package Y;

import X.C1170830gSs;
import X.C1196910h8w;
import X.RunnableC1252190ia6;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.net.SearchNetPriorityExperiment;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class AContinuationS16S0200100_26 implements Continuation {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS16S0200100_26 aContinuationS16S0200100_26, Task task) {
        Object result;
        String str = C1170830gSs.LIZ;
        SearchNetPriorityExperiment.LIZ();
        Object result2 = null;
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        SearchNiceRequestTools.LIZ(result, aContinuationS16S0200100_26.j2, (Map) aContinuationS16S0200100_26.l0);
        Function1 function1 = (Function1) aContinuationS16S0200100_26.l1;
        if (function1 == null) {
            return null;
        }
        if (task != null) {
            result2 = task.getResult();
        }
        function1.invoke(result2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0h8w] */
    public static final Object then$0(AContinuationS16S0200100_26 aContinuationS16S0200100_26, Task task) throws Exception {
        if (aContinuationS16S0200100_26.j2 > 0) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aContinuationS16S0200100_26.l0;
            ExecutorService executor = (ExecutorService) aContinuationS16S0200100_26.l1;
            Intrinsics.checkNotNull(executor);
            long j = aContinuationS16S0200100_26.j2;
            Intrinsics.checkNotNullParameter(executor, "executor");
            ?? c1196910h8w = new C1196910h8w();
            if (j > 0) {
                RunnableC1252190ia6 runnableC1252190ia6 = new RunnableC1252190ia6(c1196910h8w, executor);
                c1196910h8w.LIZIZ = runnableC1252190ia6;
                ThreadUtils.LIZJ(j, runnableC1252190ia6);
            }
            c1196910h8w.LIZJ = AFLambdaS384S0000000_26.get$arr$(26);
            objectRef.element = c1196910h8w;
        }
        if (!task.isFaulted()) {
            return Unit.INSTANCE;
        }
        throw task.getError();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0h8w] */
    public static final Object then$1(AContinuationS16S0200100_26 aContinuationS16S0200100_26, Task task) throws Exception {
        if (aContinuationS16S0200100_26.j2 > 0) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aContinuationS16S0200100_26.l0;
            ExecutorService executor = (ExecutorService) aContinuationS16S0200100_26.l1;
            Intrinsics.checkNotNull(executor);
            long j = aContinuationS16S0200100_26.j2;
            Intrinsics.checkNotNullParameter(executor, "executor");
            ?? c1196910h8w = new C1196910h8w();
            if (j > 0) {
                RunnableC1252190ia6 runnableC1252190ia6 = new RunnableC1252190ia6(c1196910h8w, executor);
                c1196910h8w.LIZIZ = runnableC1252190ia6;
                ThreadUtils.LIZJ(j, runnableC1252190ia6);
            }
            c1196910h8w.LIZJ = AFLambdaS384S0000000_26.get$arr$(27);
            objectRef.element = c1196910h8w;
        }
        if (!task.isFaulted()) {
            return Unit.INSTANCE;
        }
        throw task.getError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0003: IPUT (r2 I:long), (r0 I:Y.AContinuationS16S0200100_26) (LINE:67239939) Y.AContinuationS16S0200100_26.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0005: IPUT (r4 I:java.lang.Object), (r0 I:Y.AContinuationS16S0200100_26) (LINE:67239941) Y.AContinuationS16S0200100_26.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.AContinuationS16S0200100_26, java.lang.Object] */
    public AContinuationS16S0200100_26(long j, long j2, Map<String, String> map, Function1<Object, Unit> function1) {
        long j3;
        Object obj;
        obj.$t = function1;
        obj.j2 = j3;
        obj.l0 = obj;
        obj.l1 = map;
        ?? obj2 = new Object();
    }
}
