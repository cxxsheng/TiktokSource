package Y;

import X.C953170ano;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;

/* loaded from: classes5.dex */
public class AContinuationS91S1100000_12 implements Continuation {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS91S1100000_12 aContinuationS91S1100000_12, Task task) {
        C953170ano c953170ano = (C953170ano) aContinuationS91S1100000_12.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto-");
        sb.append(aContinuationS91S1100000_12.s0);
        c953170ano.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$1(Y.AContinuationS91S1100000_12 r13, bolts.Task r14) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS91S1100000_12.then$1(Y.AContinuationS91S1100000_12, bolts.Task):java.lang.Object");
    }

    public AContinuationS91S1100000_12(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
