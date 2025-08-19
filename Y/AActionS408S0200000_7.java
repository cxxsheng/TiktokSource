package Y;

import X.C350410Dhk;
import X.C352400Dkx;
import X.C352500Dl7;
import X.C352520Dl9;
import X.C352580DlF;
import X.C358600Dux;
import com.bytedance.android.shopping.buynow.components.SkeletonMode;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import io.reactivex.functions.Action;

/* loaded from: classes53.dex */
public class AActionS408S0200000_7 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void run$1(AActionS408S0200000_7 aActionS408S0200000_7) {
        BuyNowFragment buyNowFragment = (BuyNowFragment) aActionS408S0200000_7.l0;
        C352400Dkx c352400Dkx = buyNowFragment.k;
        if (c352400Dkx != null) {
            c352400Dkx.LIZIZ(new C352520Dl9(false, buyNowFragment.A, false, true, true, (C358600Dux) aActionS408S0200000_7.l1));
        }
    }

    public static final void run$0(AActionS408S0200000_7 aActionS408S0200000_7) {
        C352500Dl7 c352580DlF;
        boolean z;
        C352400Dkx c352400Dkx = ((BuyNowFragment) aActionS408S0200000_7.l0).k;
        if (c352400Dkx != null) {
            C350410Dhk c350410Dhk = (C350410Dhk) aActionS408S0200000_7.l1;
            if (c350410Dhk == null || (c352580DlF = c350410Dhk.LIZIZ()) == null) {
                c352580DlF = new C352580DlF();
            }
            if (((BuyNowFragment) aActionS408S0200000_7.l0).A == SkeletonMode.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            c352400Dkx.LIZ(c352580DlF, new C352520Dl9(true, z));
        }
    }

    public AActionS408S0200000_7(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
