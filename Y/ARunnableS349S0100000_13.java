package Y;

import X.C0LMC;
import X.C0LN2;
import X.C0LN3;
import X.C1351240l9r;
import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import com.bytedance.android.ad.rewarded.draw.DrawAdLoadMoreDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ARunnableS349S0100000_13 implements Runnable {
    public final int $t;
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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS349S0100000_13 aRunnableS349S0100000_13) {
        ((C0LMC) aRunnableS349S0100000_13.l0).LLLLLLLLLL();
    }

    public static final void run$0(ARunnableS349S0100000_13 aRunnableS349S0100000_13) {
        DrawAdLoadMoreDispatcher this$0 = (DrawAdLoadMoreDispatcher) aRunnableS349S0100000_13.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideLoading();
    }

    public static final void run$3(ARunnableS349S0100000_13 aRunnableS349S0100000_13) {
        C0LN2 c0ln2 = (C0LN2) aRunnableS349S0100000_13.l0;
        c0ln2.a.mViewPager.LJJIJIL(c0ln2);
    }

    public static final void run$4(ARunnableS349S0100000_13 aRunnableS349S0100000_13) {
        C0LN3 c0ln3 = (C0LN3) aRunnableS349S0100000_13.l0;
        c0ln3.a.mViewPager.LJJIJIL(c0ln3);
    }

    public static final void run$1(ARunnableS349S0100000_13 aRunnableS349S0100000_13) {
        long j;
        C1351240l9r c1351240l9r = (C1351240l9r) aRunnableS349S0100000_13.l0;
        c1351240l9r.u.pauseCurrentPlayerWithListener();
        Context context = c1351240l9r.getContext();
        if (context != null) {
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            if (Build.VERSION.SDK_INT < 26) {
                j = 30;
            } else {
                j = 15;
            }
            vibrator.vibrate(j);
        }
    }

    public ARunnableS349S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
