package Y;

import X.AbstractC20793016Ib;
import X.C0LMC;
import X.C1679380th7;
import X.C1681590tkg;
import X.C548500LWj;
import android.os.Bundle;
import android.view.ViewStub;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.hotsoon.feed.follow.ab.HtsFollowTwoColumnsAb;
import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ARunnableS152S0200000_13 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS152S0200000_13 aRunnableS152S0200000_13) {
        ((C0LMC) aRunnableS152S0200000_13.l0).i((ViewStub) aRunnableS152S0200000_13.l1, true);
    }

    public static final void run$5(ARunnableS152S0200000_13 aRunnableS152S0200000_13) {
        ((C0LMC) aRunnableS152S0200000_13.l0).h((ViewStub) aRunnableS152S0200000_13.l1, true);
    }

    public static final void run$1(ARunnableS152S0200000_13 aRunnableS152S0200000_13) {
        DetailActivity detailActivity = (DetailActivity) aRunnableS152S0200000_13.l0;
        Bundle bundle = (Bundle) aRunnableS152S0200000_13.l1;
        if (detailActivity.K.LJJJLIIL()) {
            bundle.putBoolean("forbid_rebuild", true);
        }
    }

    public static final void run$4(ARunnableS152S0200000_13 aRunnableS152S0200000_13) {
        C0LMC c0lmc = (C0LMC) aRunnableS152S0200000_13.l0;
        C1681590tkg c1681590tkg = (C1681590tkg) aRunnableS152S0200000_13.l1;
        C1679380th7 c1679380th7 = c0lmc.I;
        if (c1679380th7 != null) {
            c1679380th7.LIZIZ.onPlayerControllerRenderFirstFrameEvent(c1681590tkg);
        }
    }

    public static final void run$0(ARunnableS152S0200000_13 aRunnableS152S0200000_13) {
        C548500LWj this$0 = (C548500LWj) aRunnableS152S0200000_13.l0;
        Runnable runnable = (Runnable) aRunnableS152S0200000_13.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        if (((ArrayDeque) this$0.LIZLLL).offer(runnable)) {
            this$0.LIZ();
        } else {
            "cannot enqueue any more runnables".toString();
            throw new IllegalStateException("cannot enqueue any more runnables");
        }
    }

    public static final void run$3(ARunnableS152S0200000_13 aRunnableS152S0200000_13) {
        C0LMC c0lmc = (C0LMC) aRunnableS152S0200000_13.l0;
        AbstractC20793016Ib abstractC20793016Ib = (AbstractC20793016Ib) aRunnableS152S0200000_13.l1;
        if (!"homepage_video_hotsoon".equals(c0lmc.param.getEventType())) {
            if (!"homepage_follow".equals(c0lmc.param.getEventType()) || !HtsFollowTwoColumnsAb.LIZ()) {
                abstractC20793016Ib.post();
            }
        }
    }

    public ARunnableS152S0200000_13(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
