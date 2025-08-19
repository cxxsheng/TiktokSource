package Y;

import com.bytedance.android.ec.hybrid.xelement.ecomgiftlist.ECLynxGiftListView;
import io.reactivex.functions.Action;

/* loaded from: classes43.dex */
public class AActionS95S0101000_47 implements Action {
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
        }
    }

    public static final void run$0(AActionS95S0101000_47 aActionS95S0101000_47) {
        if (aActionS95S0101000_47.i1 < ((ECLynxGiftListView) aActionS95S0101000_47.l0).getDisposableList().size()) {
            ((ECLynxGiftListView) aActionS95S0101000_47.l0).getDisposableList().remove(aActionS95S0101000_47.i1);
        }
    }

    public static final void run$1(AActionS95S0101000_47 aActionS95S0101000_47) {
        if (aActionS95S0101000_47.i1 < ((ECLynxGiftListView) aActionS95S0101000_47.l0).getDisposableList().size()) {
            ((ECLynxGiftListView) aActionS95S0101000_47.l0).getDisposableList().remove(aActionS95S0101000_47.i1);
        }
    }

    public AActionS95S0101000_47(int i, ECLynxGiftListView eCLynxGiftListView, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = eCLynxGiftListView;
    }
}
