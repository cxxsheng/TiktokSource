package Y;

import X.C1287700jVN;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apm.trace.fps.FpsTracer;

/* loaded from: classes21.dex */
public class ASListenerS17S0100000_27 extends RecyclerView.OnScrollListener {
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

    public ASListenerS17S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS17S0100000_27 aSListenerS17S0100000_27, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            ((FpsTracer) aSListenerS17S0100000_27.l0).start();
        } else {
            ((FpsTracer) aSListenerS17S0100000_27.l0).stop();
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS17S0100000_27 aSListenerS17S0100000_27, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            ((C1287700jVN) aSListenerS17S0100000_27.l0).LJ();
        } else {
            ((C1287700jVN) aSListenerS17S0100000_27.l0).LJFF();
        }
    }
}
