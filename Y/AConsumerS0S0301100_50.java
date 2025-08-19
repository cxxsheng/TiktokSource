package Y;

import X.C1F5P;
import X.C2301611EwG;
import com.bytedance.ies.bullet.redirect.AnnieXRedirectImplProcessor;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import io.reactivex.functions.Consumer;

/* loaded from: classes47.dex */
public class AConsumerS0S0301100_50 implements Consumer {
    public final int $t;
    public int i3;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS0S0301100_50 aConsumerS0S0301100_50, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((AnnieXRedirectImplProcessor) aConsumerS0S0301100_50.l0).LIZLLL((C1F5P) aConsumerS0S0301100_50.l1, (C2301611EwG) obj, null, (IAnnieXRedirectProcessor.RedirectCallback) aConsumerS0S0301100_50.l2, jCurrentTimeMillis - aConsumerS0S0301100_50.j4, aConsumerS0S0301100_50.i3);
    }

    public static final void accept$1(AConsumerS0S0301100_50 aConsumerS0S0301100_50, Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((AnnieXRedirectImplProcessor) aConsumerS0S0301100_50.l0).LIZLLL((C1F5P) aConsumerS0S0301100_50.l1, null, (Throwable) obj, (IAnnieXRedirectProcessor.RedirectCallback) aConsumerS0S0301100_50.l2, jCurrentTimeMillis - aConsumerS0S0301100_50.j4, aConsumerS0S0301100_50.i3);
    }

    public AConsumerS0S0301100_50(AnnieXRedirectImplProcessor annieXRedirectImplProcessor, C1F5P c1f5p, IAnnieXRedirectProcessor.RedirectCallback redirectCallback, long j, int i, int i2) {
        this.$t = i2;
        this.l0 = annieXRedirectImplProcessor;
        this.l1 = c1f5p;
        this.l2 = redirectCallback;
        this.j4 = j;
        this.i3 = i;
    }
}
