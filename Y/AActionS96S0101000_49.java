package Y;

import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridManager;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackManager;
import io.reactivex.functions.Action;

/* loaded from: classes46.dex */
public class AActionS96S0101000_49 implements Action {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public static final void run$0(AActionS96S0101000_49 aActionS96S0101000_49) {
        if (aActionS96S0101000_49.i1 < ((CommodityGridManager) aActionS96S0101000_49.l0).LIZIZ().size()) {
            ((CommodityGridManager) aActionS96S0101000_49.l0).LIZIZ().remove(aActionS96S0101000_49.i1);
        }
    }

    public static final void run$1(AActionS96S0101000_49 aActionS96S0101000_49) {
        if (aActionS96S0101000_49.i1 < ((SearchListManager) aActionS96S0101000_49.l0).LIZ().size()) {
            ((SearchListManager) aActionS96S0101000_49.l0).LIZ().remove(aActionS96S0101000_49.i1);
        }
    }

    public static final void run$2(AActionS96S0101000_49 aActionS96S0101000_49) {
        if (aActionS96S0101000_49.i1 < ((SearchStackManager) aActionS96S0101000_49.l0).LIZ().size()) {
            ((SearchStackManager) aActionS96S0101000_49.l0).LIZ().remove(aActionS96S0101000_49.i1);
        }
    }

    public AActionS96S0101000_49(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
