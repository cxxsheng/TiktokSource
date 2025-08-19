package Y;

import X.C1132190fSY;
import X.C1132250fSe;
import X.C1133650fUu;
import bolts.Continuation;
import bolts.Task;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS299S0300000_25;

/* loaded from: classes19.dex */
public class AContinuationS188S0300000_25 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final Object then$0(AContinuationS188S0300000_25 aContinuationS188S0300000_25, Task task) {
        if (((C1132250fSe) aContinuationS188S0300000_25.l0).LLLLL(true) == null) {
            C1132250fSe c1132250fSe = (C1132250fSe) aContinuationS188S0300000_25.l0;
            c1132250fSe.c = new ALambdaS299S0300000_25(c1132250fSe, (C1132190fSY) aContinuationS188S0300000_25.l1, (C1133650fUu) aContinuationS188S0300000_25.l2, 14);
        } else {
            ((C1132250fSe) aContinuationS188S0300000_25.l0).LLLLLL(((C1133650fUu) aContinuationS188S0300000_25.l2).LJIJI(), (C1132190fSY) aContinuationS188S0300000_25.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f A[Catch: all -> 0x010e, TryCatch #4 {all -> 0x010e, blocks: (B:12:0x0044, B:15:0x0050, B:17:0x0056, B:19:0x005e, B:21:0x0069, B:37:0x008a, B:39:0x008f, B:40:0x0094, B:33:0x0084, B:34:0x0087, B:24:0x006e, B:41:0x0096, B:43:0x009a, B:45:0x00a2, B:47:0x00a9, B:49:0x00c0, B:50:0x0106, B:51:0x0109, B:25:0x0076), top: B:76:0x0044, inners: #3 }] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$1(Y.AContinuationS188S0300000_25 r13, bolts.Task r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS188S0300000_25.then$1(Y.AContinuationS188S0300000_25, bolts.Task):java.lang.Object");
    }

    public AContinuationS188S0300000_25(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
