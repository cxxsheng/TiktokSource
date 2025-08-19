package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class AObjectS18S0200100_4 implements Observer {
    public final int $t;
    public long j2;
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

    public static final void onChanged$0(AObjectS18S0200100_4 aObjectS18S0200100_4, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 7) {
            RecyclerView recyclerView = ((DitoViewModel) aObjectS18S0200100_4.l0).a.l;
            if (recyclerView != null) {
                final Function0 function0 = (Function0) aObjectS18S0200100_4.l1;
                TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.07pL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                }, aObjectS18S0200100_4.j2);
            }
            ((DitoViewModel) aObjectS18S0200100_4.l0).g.LJJJJ().removeObserver(aObjectS18S0200100_4);
        }
    }

    public static final void onChanged$1(AObjectS18S0200100_4 aObjectS18S0200100_4, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 7) {
            RecyclerView recyclerView = ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aObjectS18S0200100_4.l0).a.l;
            if (recyclerView != null) {
                final Function0 function0 = (Function0) aObjectS18S0200100_4.l1;
                TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.07pM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                }, aObjectS18S0200100_4.j2);
            }
            ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aObjectS18S0200100_4.l0).g.LJJJJI().removeObserver(aObjectS18S0200100_4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0007: IPUT (r5 I:java.lang.Object), (r0 I:Y.AObjectS18S0200100_4) (LINE:67239943) Y.AObjectS18S0200100_4.l1 java.lang.Object, block:B:2:0x0000 */
    public AObjectS18S0200100_4(Object obj, DitoViewModel ditoViewModel, long j, Function0<Boolean> function0) {
        Object obj2;
        this.$t = function0;
        this.l0 = obj;
        this.j2 = ditoViewModel;
        this.l1 = obj2;
    }
}
