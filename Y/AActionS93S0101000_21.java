package Y;

import com.ss.android.ugc.aweme.xsearch.commoditylist.SearchCommodityListForLynx;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalForLynx;
import com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackForLynx;
import io.reactivex.functions.Action;

/* loaded from: classes15.dex */
public class AActionS93S0101000_21 implements Action {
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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public static final void run$0(AActionS93S0101000_21 aActionS93S0101000_21) {
        if (aActionS93S0101000_21.i1 < ((SearchCommodityListForLynx) aActionS93S0101000_21.l0).getDisposableList().size()) {
            ((SearchCommodityListForLynx) aActionS93S0101000_21.l0).getDisposableList().remove(aActionS93S0101000_21.i1);
        }
    }

    public static final void run$1(AActionS93S0101000_21 aActionS93S0101000_21) {
        if (aActionS93S0101000_21.i1 < ((SearchCommodityListForLynx) aActionS93S0101000_21.l0).getDisposableList().size()) {
            ((SearchCommodityListForLynx) aActionS93S0101000_21.l0).getDisposableList().remove(aActionS93S0101000_21.i1);
        }
    }

    public static final void run$2(AActionS93S0101000_21 aActionS93S0101000_21) {
        if (aActionS93S0101000_21.i1 < ((SearchHorizontalForLynx) aActionS93S0101000_21.l0).getDisposableList().size()) {
            ((SearchHorizontalForLynx) aActionS93S0101000_21.l0).getDisposableList().remove(aActionS93S0101000_21.i1);
        }
    }

    public static final void run$3(AActionS93S0101000_21 aActionS93S0101000_21) {
        if (aActionS93S0101000_21.i1 < ((SearchHorizontalForLynx) aActionS93S0101000_21.l0).getDisposableList().size()) {
            ((SearchHorizontalForLynx) aActionS93S0101000_21.l0).getDisposableList().remove(aActionS93S0101000_21.i1);
        }
    }

    public static final void run$4(AActionS93S0101000_21 aActionS93S0101000_21) {
        if (aActionS93S0101000_21.i1 < ((SearchStackForLynx) aActionS93S0101000_21.l0).getDisposableList().size()) {
            ((SearchStackForLynx) aActionS93S0101000_21.l0).getDisposableList().remove(aActionS93S0101000_21.i1);
        }
    }

    public static final void run$5(AActionS93S0101000_21 aActionS93S0101000_21) {
        if (aActionS93S0101000_21.i1 < ((SearchStackForLynx) aActionS93S0101000_21.l0).getDisposableList().size()) {
            ((SearchStackForLynx) aActionS93S0101000_21.l0).getDisposableList().remove(aActionS93S0101000_21.i1);
        }
    }

    public AActionS93S0101000_21(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
