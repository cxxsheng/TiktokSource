package Y;

import X.C20632215hd;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.ecomfollow.EcomFollowStoreMonitorKt;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailPerformanceMonitorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ASListenerS9S0000000_42 extends RecyclerView.OnScrollListener {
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

    public ASListenerS9S0000000_42(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS9S0000000_42 aSListenerS9S0000000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            ((C20632215hd) EcomFollowStoreMonitorKt.LIZ.getValue()).LJ("ecom_follow_store_monitor");
            return;
        }
        ((C20632215hd) EcomFollowStoreMonitorKt.LIZ.getValue()).LJFF("ecom_follow_store_monitor");
    }

    public static final void onScrollStateChanged$1(ASListenerS9S0000000_42 aSListenerS9S0000000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1 || i == 2) {
                TagDetailPerformanceMonitorKt.LIZ().LJ("ec_tag_detail");
            }
        } else {
            TagDetailPerformanceMonitorKt.LIZ().LJFF("ec_tag_detail");
        }
        super.onScrollStateChanged(recyclerView, i);
    }
}
