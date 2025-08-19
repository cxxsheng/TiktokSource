package Y;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ASListenerS4S0000000_14 extends RecyclerView.OnScrollListener {
    public final int $t;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (this.$t != 0) {
            super.onScrollStateChanged(recyclerView, i);
        } else {
            onScrollStateChanged$0(this, recyclerView, i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 1:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS4S0000000_14(int i) {
        this.$t = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS4S0000000_14 aSListenerS4S0000000_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            AsyncTaskKt.asyncEvent("category_scroll_event", new Runnable() { // from class: X.0OIP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new ECEventV3() { // from class: X.0OIO
                        {
                            LIZLLL("enter_from_merge", C622130OLo.LJFF());
                            LIZLLL("enter_method", C622130OLo.LJIIJJI("enter_method"));
                            LIZLLL("action_type", C622130OLo.LJIIJJI("action_type"));
                            LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
                            LIZLLL("room_id", C622130OLo.LJIIJJI("room_id"));
                            LIZLLL("request_id", C622130OLo.LJIIJJI("request_id"));
                            LIZLLL("group_id", C622130OLo.LJIIJJI("group_id"));
                            LIZLLL("ecom_group_type", "live");
                            LIZLLL("EVENT_ORIGIN_FEATURE", "TEMAI");
                        }
                    }.LJII();
                }
            });
        }
    }

    public static final void onScrolled$0(ASListenerS4S0000000_14 aSListenerS4S0000000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$1(ASListenerS4S0000000_14 aSListenerS4S0000000_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }
}
