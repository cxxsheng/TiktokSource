package Y;

import X.C10KX;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.ui.BlackListActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ARunnableS44S0101000_38 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.lang.Runnable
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS44S0101000_38 aRunnableS44S0101000_38) {
        BlackListActivity blackListActivity = (BlackListActivity) aRunnableS44S0101000_38.l0;
        blackListActivity.g.notifyItemChanged(aRunnableS44S0101000_38.i1);
    }

    public static final void run$1(ARunnableS44S0101000_38 aRunnableS44S0101000_38) {
        C10KX this$0 = (C10KX) aRunnableS44S0101000_38.l0;
        int i = aRunnableS44S0101000_38.i1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL.add(Integer.valueOf(i));
        RecyclerView recyclerView = this$0.LIZJ.e;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public static final void run$2(ARunnableS44S0101000_38 aRunnableS44S0101000_38) {
        C10KX this$0 = (C10KX) aRunnableS44S0101000_38.l0;
        int i = aRunnableS44S0101000_38.i1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL.remove(Integer.valueOf(i));
        RecyclerView recyclerView = this$0.LIZJ.e;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public ARunnableS44S0101000_38(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
