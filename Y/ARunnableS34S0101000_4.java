package Y;

import X.C0LMC;
import com.ss.android.ugc.aweme.experiment.OfflineModeExperiment;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes45.dex */
public class ARunnableS34S0101000_4 implements Runnable {
    public final int $t;
    public int i1;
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS34S0101000_4 aRunnableS34S0101000_4) {
        int i = aRunnableS34S0101000_4.i1;
        Aweme aweme = (Aweme) aRunnableS34S0101000_4.l0;
        if (OfflineModeLiteExp.LIZ()) {
            OfflineModeCacheVideoManager.LIZ().LJJIIJ(i, aweme);
        }
    }

    public static final void run$1(ARunnableS34S0101000_4 aRunnableS34S0101000_4) {
        int i = aRunnableS34S0101000_4.i1;
        Aweme aweme = (Aweme) aRunnableS34S0101000_4.l0;
        if (OfflineModeExperiment.LIZIZ()) {
            OfflineModeCacheVideoManager.LIZ().LJJIIJ(i, aweme);
        }
    }

    public static final void run$2(ARunnableS34S0101000_4 aRunnableS34S0101000_4) {
        C0LMC c0lmc = (C0LMC) aRunnableS34S0101000_4.l0;
        int i = aRunnableS34S0101000_4.i1;
        int i2 = c0lmc.mCurrentPosition;
        if (i < i2) {
            while (true) {
                i2++;
                if (i2 >= c0lmc.getItemCount()) {
                    break;
                }
                Aweme awemeLLLJIL = c0lmc.LLLJIL(i2);
                if (awemeLLLJIL != null && !awemeLLLJIL.isLive()) {
                    if (i2 >= 0) {
                    }
                }
            }
        } else {
            i2--;
            while (i2 >= 0) {
                Aweme awemeLLLJIL2 = c0lmc.LLLJIL(i2);
                if (awemeLLLJIL2 != null && !awemeLLLJIL2.isLive()) {
                    if (i2 < c0lmc.getItemCount()) {
                        c0lmc.setCurrentItem(i2, true);
                        return;
                    }
                } else {
                    i2--;
                }
            }
        }
        if (!c0lmc.getUserVisibleHint() || c0lmc.getActivity() == null) {
            return;
        }
        c0lmc.getActivity().finish();
    }

    public ARunnableS34S0101000_4(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
