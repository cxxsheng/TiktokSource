package Y;

import X.C1916390zrO;
import X.C1916670zrq;
import X.C2383601ICl;
import X.C2383611ICm;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public class ASListenerS38S0100000_52 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS38S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS38S0100000_52 aSListenerS38S0100000_52, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C2383601ICl c2383601ICl = (C2383601ICl) aSListenerS38S0100000_52.l0;
                    if (!c2383601ICl.LJIILIIL) {
                        DitoStickLayout ditoStickLayout = c2383601ICl.LJI;
                        if (ditoStickLayout != null) {
                            ditoStickLayout.addOnLayoutChangeListener((View.OnLayoutChangeListener) c2383601ICl.LJIILJJIL.getValue());
                        }
                        C1916670zrq.LIZ.d("DitoSmoothScrollHelper", "start listening for layout change");
                        return;
                    }
                    return;
                }
                return;
            }
            ((C2383601ICl) aSListenerS38S0100000_52.l0).LJIIL = true;
            return;
        }
        final C2383601ICl c2383601ICl2 = (C2383601ICl) aSListenerS38S0100000_52.l0;
        TimonTransmit.android_view_View_postDelayed(c2383601ICl2.LIZ, new Runnable() { // from class: X.1ICp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2383601ICl c2383601ICl3 = c2383601ICl2;
                DitoStickLayout ditoStickLayout2 = c2383601ICl3.LJI;
                if (ditoStickLayout2 != null) {
                    ditoStickLayout2.removeOnLayoutChangeListener((View.OnLayoutChangeListener) c2383601ICl3.LJIILJJIL.getValue());
                }
                C1916670zrq.LIZ.d("DitoSmoothScrollHelper", "remove listening for layout change");
            }
        }, 100L);
        ((C2383601ICl) aSListenerS38S0100000_52.l0).LIZ.removeOnScrollListener(aSListenerS38S0100000_52);
        C1916670zrq.LIZ.d("DitoSmoothScrollHelper", "remove listening for scroll State");
    }

    public static final void onScrollStateChanged$1(ASListenerS38S0100000_52 aSListenerS38S0100000_52, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C2383611ICm c2383611ICm = (C2383611ICm) aSListenerS38S0100000_52.l0;
                    if (!c2383611ICm.LJIILIIL) {
                        com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayout = c2383611ICm.LJI;
                        if (ditoStickLayout != null) {
                            ditoStickLayout.addOnLayoutChangeListener((View.OnLayoutChangeListener) c2383611ICm.LJIILJJIL.getValue());
                        }
                        C1916390zrO.LIZ.d("DitoSmoothScrollHelper", "start listening for layout change");
                        return;
                    }
                    return;
                }
                return;
            }
            ((C2383611ICm) aSListenerS38S0100000_52.l0).LJIIL = true;
            return;
        }
        final C2383611ICm c2383611ICm2 = (C2383611ICm) aSListenerS38S0100000_52.l0;
        TimonTransmit.android_view_View_postDelayed(c2383611ICm2.LIZ, new Runnable() { // from class: X.1ICq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2383611ICm c2383611ICm3 = c2383611ICm2;
                com.bytedance.locallife.dito.baseview.DitoStickLayout ditoStickLayout2 = c2383611ICm3.LJI;
                if (ditoStickLayout2 != null) {
                    ditoStickLayout2.removeOnLayoutChangeListener((View.OnLayoutChangeListener) c2383611ICm3.LJIILJJIL.getValue());
                }
                C1916390zrO.LIZ.d("DitoSmoothScrollHelper", "remove listening for layout change");
            }
        }, 100L);
        ((C2383611ICm) aSListenerS38S0100000_52.l0).LIZ.removeOnScrollListener(aSListenerS38S0100000_52);
        C1916390zrO.LIZ.d("DitoSmoothScrollHelper", "remove listening for scroll State");
    }
}
