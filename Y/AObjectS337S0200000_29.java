package Y;

import X.AbstractC1367260lZh;
import X.C1362400lRr;
import android.widget.CompoundButton;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class AObjectS337S0200000_29 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS337S0200000_29 aObjectS337S0200000_29) {
        AbstractC1367260lZh abstractC1367260lZh = (AbstractC1367260lZh) aObjectS337S0200000_29.l0;
        abstractC1367260lZh.f3277m = (List) aObjectS337S0200000_29.l1;
        abstractC1367260lZh.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS337S0200000_29 aObjectS337S0200000_29) {
        TimonTransmit.android_view_View_post((CompoundButton) aObjectS337S0200000_29.l0, ((C1362400lRr) aObjectS337S0200000_29.l1).j);
        return Unit.INSTANCE;
    }

    public AObjectS337S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
