package Y;

import com.bytedance.jedi.arch.internal.SerialExecutor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ARunnableS148S0200000_7 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS148S0200000_7 aRunnableS148S0200000_7) {
        Runnable r = (Runnable) aRunnableS148S0200000_7.l0;
        SerialExecutor this$0 = (SerialExecutor) aRunnableS148S0200000_7.l1;
        Intrinsics.checkNotNullParameter(r, "$r");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            r.run();
        } finally {
            this$0.LIZ();
        }
    }

    public static final void run$1(ARunnableS148S0200000_7 aRunnableS148S0200000_7) {
        Runnable r = (Runnable) aRunnableS148S0200000_7.l0;
        com.bytedance.jedi.model.util.SerialExecutor this$0 = (com.bytedance.jedi.model.util.SerialExecutor) aRunnableS148S0200000_7.l1;
        Intrinsics.checkNotNullParameter(r, "$r");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            r.run();
        } finally {
            this$0.LIZ();
        }
    }

    public ARunnableS148S0200000_7(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
