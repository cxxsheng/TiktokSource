package Y;

import X.C1908090ze0;
import X.C1908120ze3;
import android.view.View;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* loaded from: classes32.dex */
public class AObjectS76S1200000_37 implements Observer {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS76S1200000_37 aObjectS76S1200000_37, Object obj) {
        ((BaseDitoView) aObjectS76S1200000_37.l1).getDataCenter().LJL().setValue(new C1908090ze0((View) aObjectS76S1200000_37.l2, (BaseDitoView) aObjectS76S1200000_37.l1, aObjectS76S1200000_37.s0));
    }

    public static final void onChanged$1(AObjectS76S1200000_37 aObjectS76S1200000_37, Object obj) {
        ((com.bytedance.locallife.dito.core.BaseDitoView) aObjectS76S1200000_37.l1).getDataCenter().LJLI().setValue(new C1908120ze3((View) aObjectS76S1200000_37.l2, (com.bytedance.locallife.dito.core.BaseDitoView) aObjectS76S1200000_37.l1, aObjectS76S1200000_37.s0));
    }

    public AObjectS76S1200000_37(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj2;
        this.l2 = obj;
        this.s0 = str;
    }
}
