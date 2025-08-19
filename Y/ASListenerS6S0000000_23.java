package Y;

import X.C985260bdZ;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.guide.LowActiveUserGuide;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ASListenerS6S0000000_23 extends RecyclerView.OnScrollListener {
    public final int $t;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 1:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
        }
    }

    public ASListenerS6S0000000_23(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS6S0000000_23 aSListenerS6S0000000_23, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            C985260bdZ.LJII("after_scroll");
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS6S0000000_23 aSListenerS6S0000000_23, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (LowActiveUserGuide.LJIILJJIL) {
            return;
        }
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        LowActiveUserGuide.LJIILJJIL = z;
    }

    public static final void onScrolled$0(ASListenerS6S0000000_23 aSListenerS6S0000000_23, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }
}
