package Y;

import X.C677850Qbc;
import X.C723400SJb;
import X.C723410SJc;
import X.C723430SJe;
import X.C723440SJf;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes10.dex */
public class ACallableS52S0101000_17 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS52S0101000_17 aCallableS52S0101000_17) {
        if (!NetUtils.LIZJ(((C723430SJe) aCallableS52S0101000_17.l0).c)) {
            CreativeStyleToastFactory.LIZIZ(R.string.network_unavailable, ((C723430SJe) aCallableS52S0101000_17.l0).c);
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110828, ((C723430SJe) aCallableS52S0101000_17.l0).c);
        }
        ((C723430SJe) aCallableS52S0101000_17.l0).LLLLIL(aCallableS52S0101000_17.i1, 3);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS52S0101000_17 aCallableS52S0101000_17) {
        if (!NetUtils.LIZJ(((C723400SJb) aCallableS52S0101000_17.l0).c)) {
            CreativeStyleToastFactory.LIZIZ(R.string.network_unavailable, ((C723400SJb) aCallableS52S0101000_17.l0).c);
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110828, ((C723400SJb) aCallableS52S0101000_17.l0).c);
        }
        ((C723400SJb) aCallableS52S0101000_17.l0).LLLLIL(aCallableS52S0101000_17.i1, 3);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS52S0101000_17 aCallableS52S0101000_17) {
        int i;
        if (!NetUtils.LIZJ(((C723440SJf) aCallableS52S0101000_17.l0).c)) {
            i = R.string.network_unavailable;
        } else {
            i = R.string.__res_0x7f110828;
        }
        AppCompatActivity appCompatActivity = ((C723440SJf) aCallableS52S0101000_17.l0).c;
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = ((C723440SJf) aCallableS52S0101000_17.l0).c.getString(i);
        CreativeStyleToastFactory.LIZ(appCompatActivity, c677850Qbc).show();
        ((C723440SJf) aCallableS52S0101000_17.l0).LLLLIL(aCallableS52S0101000_17.i1, 3);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS52S0101000_17 aCallableS52S0101000_17) {
        if (!NetUtils.LIZJ(((C723410SJc) aCallableS52S0101000_17.l0).c)) {
            CreativeStyleToastFactory.LIZIZ(R.string.network_unavailable, ((C723410SJc) aCallableS52S0101000_17.l0).c);
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f110828, ((C723410SJc) aCallableS52S0101000_17.l0).c);
        }
        ((C723410SJc) aCallableS52S0101000_17.l0).LLLLIL(aCallableS52S0101000_17.i1, 3);
        return Unit.INSTANCE;
    }

    public ACallableS52S0101000_17(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
