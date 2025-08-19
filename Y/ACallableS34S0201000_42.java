package Y;

import android.app.Activity;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes38.dex */
public class ACallableS34S0201000_42 implements Callable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS34S0201000_42 aCallableS34S0201000_42) {
        Activity activity = (Activity) aCallableS34S0201000_42.l0;
        List list = (List) aCallableS34S0201000_42.l1;
        PoiServiceImpl.LLJJJJLIIL().LLFZ(aCallableS34S0201000_42.i2, activity, list);
        return null;
    }

    public static final Object call$1(ACallableS34S0201000_42 aCallableS34S0201000_42) {
        Activity activity = (Activity) aCallableS34S0201000_42.l0;
        List list = (List) aCallableS34S0201000_42.l1;
        PoiServiceImpl.LLJJJJLIIL().LLFZ(aCallableS34S0201000_42.i2, activity, list);
        return null;
    }

    public ACallableS34S0201000_42(Activity activity, int i, List list, int i2) {
        this.$t = i2;
        this.l0 = activity;
        this.l1 = list;
        this.i2 = i;
    }
}
