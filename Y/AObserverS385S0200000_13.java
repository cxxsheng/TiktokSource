package Y;

import X.C0M64;
import X.C1221160hm3;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;

/* loaded from: classes6.dex */
public class AObserverS385S0200000_13 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onChanged$1(AObserverS385S0200000_13 aObserverS385S0200000_13, Object obj) {
        if (((C0M64) aObserverS385S0200000_13.l1).a.compareAndSet(true, false)) {
            ((Observer) aObserverS385S0200000_13.l0).onChanged(obj);
        }
    }

    public static final void onChanged$0(AObserverS385S0200000_13 aObserverS385S0200000_13, Object obj) {
        ((Number) obj).intValue();
        C1221160hm3 c1221160hm3 = (C1221160hm3) aObserverS385S0200000_13.l0;
        QModel qModel = (QModel) aObserverS385S0200000_13.l1;
        List<QUIModule> list = c1221160hm3.a;
        if (list != null) {
            for (QUIModule qUIModule : list) {
                if (qUIModule.visibility(qModel) == 0) {
                    c1221160hm3.getQContext().getUiManager().setVisibility(qUIModule.getClass(), 0);
                    return;
                }
            }
        }
    }

    public AObserverS385S0200000_13(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
