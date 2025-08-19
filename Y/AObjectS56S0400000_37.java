package Y;

import X.C1911940zkD;
import X.C1911960zkF;
import X.C1915450zps;
import X.C1915460zpt;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.ALambdaS63S0500000_37;

/* loaded from: classes32.dex */
public class AObjectS56S0400000_37 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final void onChanged$0(AObjectS56S0400000_37 aObjectS56S0400000_37, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 7) {
                ((DitoLocateActionHandler) aObjectS56S0400000_37.l0).LIZLLL((C1911940zkD) aObjectS56S0400000_37.l1, (C1915450zps) aObjectS56S0400000_37.l2);
                ((DitoLocateActionHandler) aObjectS56S0400000_37.l0).a.g.LJJJJ().removeObserver(aObjectS56S0400000_37);
                return;
            } else if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == 5) {
                return;
            }
        }
        DitoLocateActionHandler ditoLocateActionHandler = (DitoLocateActionHandler) aObjectS56S0400000_37.l0;
        RecyclerView recyclerView = ditoLocateActionHandler.a.a.l;
        if (recyclerView != null) {
            C1915450zps c1915450zps = (C1915450zps) aObjectS56S0400000_37.l2;
            ditoLocateActionHandler.LIZ(recyclerView, new ALambdaS63S0500000_37(num, (Integer) aObjectS56S0400000_37.l3, (AbstractInteractBehavior<? extends View>) ditoLocateActionHandler, (DitoLocateActionHandler) aObjectS56S0400000_37.l1, (C1911940zkD) c1915450zps, (C1915450zps) 1), c1915450zps.LJIIJ);
        }
        ((DitoLocateActionHandler) aObjectS56S0400000_37.l0).a.g.LJJJJ().removeObserver(aObjectS56S0400000_37);
    }

    public static final void onChanged$1(AObjectS56S0400000_37 aObjectS56S0400000_37, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 7) {
                ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS56S0400000_37.l0).LIZLLL((C1911960zkF) aObjectS56S0400000_37.l1, (C1915460zpt) aObjectS56S0400000_37.l2);
                ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS56S0400000_37.l0).a.g.LJJJJI().removeObserver(aObjectS56S0400000_37);
                return;
            } else if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == 5) {
                return;
            }
        }
        com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler ditoLocateActionHandler = (com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS56S0400000_37.l0;
        RecyclerView recyclerView = ditoLocateActionHandler.a.a.l;
        if (recyclerView != null) {
            C1915460zpt c1915460zpt = (C1915460zpt) aObjectS56S0400000_37.l2;
            ditoLocateActionHandler.LIZ(recyclerView, new ALambdaS63S0500000_37(num, (Integer) aObjectS56S0400000_37.l3, (com.bytedance.locallife.dito.interact.AbstractInteractBehavior<? extends View>) ditoLocateActionHandler, (com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS56S0400000_37.l1, (C1911960zkF) c1915460zpt, (C1915460zpt) 3), c1915460zpt.LJIIJ);
        }
        ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS56S0400000_37.l0).a.g.LJJJJI().removeObserver(aObjectS56S0400000_37);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS56S0400000_37(Object obj, DitoLocateActionHandler ditoLocateActionHandler, C1911940zkD c1911940zkD, C1915450zps c1915450zps, AbstractInteractBehavior<? extends View> abstractInteractBehavior) {
        this.$t = abstractInteractBehavior;
        this.l0 = obj;
        this.l1 = ditoLocateActionHandler;
        this.l2 = c1911940zkD;
        this.l3 = c1915450zps;
    }
}
