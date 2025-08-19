package Y;

import X.C1854550yFe;
import X.C1866710yZG;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ASListenerS0S0000000_2 extends RecyclerView.OnScrollListener {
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
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS0S0000000_2(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0000000_2 aSListenerS0S0000000_2, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0000000_2 aSListenerS0S0000000_2, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            new C1854550yFe();
            C1866710yZG.LJFF("birthday_card_slide", new HashMap());
        }
    }
}
