package Y;

import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.swipe.DragSwipeType;

/* loaded from: classes22.dex */
public class ARunnableS18S0110000_28 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS18S0110000_28 aRunnableS18S0110000_28) {
        DetailActivity detailActivity = (DetailActivity) aRunnableS18S0110000_28.l0;
        boolean z = aRunnableS18S0110000_28.z1;
        if (detailActivity.getIntent() != null) {
            String stringExtra = detailActivity.getIntent().getStringExtra("detail_drag_swipe_type");
            boolean booleanExtra = detailActivity.getIntent().getBooleanExtra("drag_to_exit", false);
            if (stringExtra != null) {
                if (z) {
                    detailActivity.F4(DragSwipeType.valueOf(stringExtra));
                    return;
                }
                return;
            } else if (booleanExtra) {
                detailActivity.H4();
                return;
            }
        }
        detailActivity.E4(0);
    }

    public static final void run$1(ARunnableS18S0110000_28 aRunnableS18S0110000_28) {
        DetailActivity detailActivity = (DetailActivity) aRunnableS18S0110000_28.l0;
        boolean z = aRunnableS18S0110000_28.z1;
        if (detailActivity.getIntent() != null) {
            String stringExtra = detailActivity.getIntent().getStringExtra("detail_drag_swipe_type");
            detailActivity.T = detailActivity.getIntent().getIntExtra("detail_slide_back_style", -1);
            boolean booleanExtra = detailActivity.getIntent().getBooleanExtra("drag_to_exit", false);
            if (stringExtra != null) {
                if (z) {
                    detailActivity.F4(DragSwipeType.valueOf(stringExtra));
                    return;
                }
                return;
            } else if (booleanExtra) {
                detailActivity.H4();
                return;
            }
        }
        int i = detailActivity.T;
        if (i < 0) {
            return;
        }
        detailActivity.E4(i);
    }

    public ARunnableS18S0110000_28(DetailActivity detailActivity, boolean z, int i) {
        this.$t = i;
        this.l0 = detailActivity;
        this.z1 = z;
    }
}
