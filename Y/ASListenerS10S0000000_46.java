package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ASListenerS10S0000000_46 extends RecyclerView.OnScrollListener {
    public final int $t;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS10S0000000_46(int i) {
        this.$t = i;
    }

    public static final void onScrolled$1(ASListenerS10S0000000_46 aSListenerS10S0000000_46, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
            FirstScreenCoverDisplayManager.LJIIJ(FirstScreenCoverDisplayManager.StopRecordType.Scroll);
        }
    }
}
