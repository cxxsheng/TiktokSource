package Y;

import X.C1856220yIL;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ASListenerS8S0000000_35 extends RecyclerView.OnScrollListener {
    public final int $t;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS8S0000000_35(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS8S0000000_35 aSListenerS8S0000000_35, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1856220yIL.LIZ();
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS8S0000000_35 aSListenerS8S0000000_35, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1856220yIL.LIZ();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS8S0000000_35 aSListenerS8S0000000_35, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1856220yIL.LIZ();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS8S0000000_35 aSListenerS8S0000000_35, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C1856220yIL.LIZ();
        }
    }
}
