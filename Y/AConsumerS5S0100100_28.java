package Y;

import X.C1302780jth;
import X.C1345970l1M;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;

/* loaded from: classes22.dex */
public class AConsumerS5S0100100_28 implements Consumer {
    public final int $t;
    public long j1;
    public Object l0;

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

    public static final void accept$0(AConsumerS5S0100100_28 aConsumerS5S0100100_28, Object obj) {
        C1302780jth c1302780jth = (C1302780jth) aConsumerS5S0100100_28.l0;
        c1302780jth.LJFF(aConsumerS5S0100100_28.j1, c1302780jth.LIZLLL, false);
    }

    public static final void accept$1(AConsumerS5S0100100_28 aConsumerS5S0100100_28, Object obj) {
        C1345970l1M c1345970l1M = (C1345970l1M) aConsumerS5S0100100_28.l0;
        c1345970l1M.LJ(aConsumerS5S0100100_28.j1, c1345970l1M.LJ.getString(R.string.__res_0x7f110910), ((Throwable) obj).toString());
    }

    public AConsumerS5S0100100_28(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
