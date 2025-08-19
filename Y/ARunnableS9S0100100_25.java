package Y;

import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ARunnableS9S0100100_25 implements Runnable {
    public final int $t;
    public long j1;
    public Object l0;

    public static final void run$0(ARunnableS9S0100100_25 aRunnableS9S0100100_25) {
        NLETemplateSource.LIZJ((NLETemplateSource) aRunnableS9S0100100_25.l0, aRunnableS9S0100100_25.j1);
    }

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

    public static final void run$1(ARunnableS9S0100100_25 aRunnableS9S0100100_25) {
        AbsMessageDataSource this$0 = (AbsMessageDataSource) aRunnableS9S0100100_25.l0;
        long j = aRunnableS9S0100100_25.j1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL().LIZ(j);
    }

    public ARunnableS9S0100100_25(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
