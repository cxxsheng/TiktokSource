package Y;

import com.byted.cast.common.Logger;
import com.byted.cast.common.performance.CrashUtil;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.drawable.DoubleColorBallAnimationViewOld;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dux.DoubleColorInitConfigServiceImpl;

/* loaded from: classes43.dex */
public class ARunnableS169S0000000_47 implements Runnable {
    public final int $t;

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

    public ARunnableS169S0000000_47(int i) {
        this.$t = i;
    }

    public static final void run$2(ARunnableS169S0000000_47 aRunnableS169S0000000_47) {
        int i = DoubleColorBallAnimationView.f;
        DoubleColorBallAnimationView.h = DoubleColorInitConfigServiceImpl.LJI().LJFF();
    }

    public static final void run$3(ARunnableS169S0000000_47 aRunnableS169S0000000_47) {
        DoubleColorBallAnimationViewOld.u = DoubleColorInitConfigServiceImpl.LJI().LIZIZ();
    }

    public static final void run$4(ARunnableS169S0000000_47 aRunnableS169S0000000_47) {
        DoubleColorBallAnimationViewOld.s = DoubleColorInitConfigServiceImpl.LJI().LIZLLL();
    }

    public static final void run$0(ARunnableS169S0000000_47 aRunnableS169S0000000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Current process fds info:");
        sb.append(CrashUtil.getFds());
        Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
    }

    public static final void run$1(ARunnableS169S0000000_47 aRunnableS169S0000000_47) {
        int i = DoubleColorBallAnimationView.f;
        String[] strArrLIZ = DoubleColorInitConfigServiceImpl.LJI().LIZ();
        if (strArrLIZ != null && strArrLIZ.length > 0) {
            DoubleColorBallAnimationView.j = strArrLIZ;
        }
    }
}
