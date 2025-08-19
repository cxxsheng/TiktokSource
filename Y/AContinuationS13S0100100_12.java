package Y;

import X.InterfaceC537170KvI;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import java.util.Map;
import kotlin.Unit;

/* loaded from: classes5.dex */
public class AContinuationS13S0100100_12 implements Continuation {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static final Object then$0(AContinuationS13S0100100_12 aContinuationS13S0100100_12, Task task) {
        ((InterfaceC537170KvI) aContinuationS13S0100100_12.l0).onSuccess(task.getResult());
        TerminalMonitor.monitorStatusRate("feedback_cost_time", (int) (System.currentTimeMillis() - aContinuationS13S0100100_12.j1), null);
        return null;
    }

    public static final Object then$1(AContinuationS13S0100100_12 aContinuationS13S0100100_12, Task task) {
        Object result;
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        SearchNiceRequestTools.LIZ(result, aContinuationS13S0100100_12.j1, (Map) aContinuationS13S0100100_12.l0);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS13S0100100_12 aContinuationS13S0100100_12, Task task) {
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aContinuationS13S0100100_12.l0;
        long j = aContinuationS13S0100100_12.j1;
        iReturn.onSuccess(task.getResult());
        TerminalMonitor.monitorStatusRate("feedback_cost_time", (int) (System.currentTimeMillis() - j), null);
        return null;
    }

    public AContinuationS13S0100100_12(long j, Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
