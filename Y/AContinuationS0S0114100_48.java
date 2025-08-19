package Y;

import X.C2248231CsM;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelper;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AContinuationS0S0114100_48 implements Continuation {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public int i5;
    public long j6;
    public Object l0;
    public boolean z1;

    @Override // bolts.Continuation
    public final Object then(Task<Integer> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS0S0114100_48 aContinuationS0S0114100_48, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C2248231CsM.LJ("delay");
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        int iIntValue = ((Number) result).intValue();
        ((MessageTabDotHelper) aContinuationS0S0114100_48.l0).LIZ(iIntValue, aContinuationS0S0114100_48.i2, aContinuationS0S0114100_48.i3, aContinuationS0S0114100_48.i4, aContinuationS0S0114100_48.i5, aContinuationS0S0114100_48.j6, aContinuationS0S0114100_48.z1);
        return null;
    }

    public static final Object then$1(AContinuationS0S0114100_48 aContinuationS0S0114100_48, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        C2248231CsM.LJ("delay");
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        ((MessageTabDotHelperNew) aContinuationS0S0114100_48.l0).LIZ((Map) result, aContinuationS0S0114100_48.i2, aContinuationS0S0114100_48.i3, aContinuationS0S0114100_48.z1, aContinuationS0S0114100_48.i4, aContinuationS0S0114100_48.i5, aContinuationS0S0114100_48.j6);
        return null;
    }

    public AContinuationS0S0114100_48(Object obj, int i, int i2, boolean z, int i3, int i4, long j, int i5) {
        this.$t = i5;
        this.l0 = obj;
        this.i2 = i;
        this.i3 = i2;
        this.z1 = z;
        this.i4 = i3;
        this.i5 = i4;
        this.j6 = j;
    }
}
