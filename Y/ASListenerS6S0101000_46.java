package Y;

import X.C2180301AEn;
import X.C2181321AIl;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ASListenerS6S0101000_46 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1;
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

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS6S0101000_46(C2180301AEn c2180301AEn, C2180301AEn<Object> c2180301AEn2) {
        this.$t = c2180301AEn2;
        this.l0 = c2180301AEn;
    }

    public ASListenerS6S0101000_46(C2181321AIl c2181321AIl, int i, int i2) {
        this.$t = i2;
        this.l0 = c2181321AIl;
        this.i1 = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS6S0101000_46 aSListenerS6S0101000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            recyclerView.removeOnScrollListener(aSListenerS6S0101000_46);
            ((C2181321AIl) aSListenerS6S0101000_46.l0).LIZIZ(recyclerView, aSListenerS6S0101000_46.i1);
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS6S0101000_46 aSListenerS6S0101000_46, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((C2180301AEn) aSListenerS6S0101000_46.l0).LIZJ(0, null);
        } else if (aSListenerS6S0101000_46.i1 == 0) {
            ((C2180301AEn) aSListenerS6S0101000_46.l0).LIZIZ(0, null);
        }
        aSListenerS6S0101000_46.i1 = i;
    }
}
