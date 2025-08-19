package Y;

import X.C0R8G;
import X.C0TH7;
import X.C1339120kqJ;
import X.C1G59;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEUtils;

/* loaded from: classes9.dex */
public class ARunnableS43S1100000_16 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static final void run$0(ARunnableS43S1100000_16 aRunnableS43S1100000_16) {
        C0TH7 c0th7 = (C0TH7) aRunnableS43S1100000_16.l1;
        String str = aRunnableS43S1100000_16.s0;
        if (c0th7.N.get() > 0 && c0th7.L != null && c0th7.getActivity() != null && !c0th7.getActivity().isFinishing()) {
            c0th7.L.dismiss();
            FragmentActivity activity = c0th7.getActivity();
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = str;
            c0th7.L = CreativeStyleProgressFactory.LIZ(activity, 1002, creativeStyleProgressBuilder).LIZ();
        }
    }

    public static final void run$1(ARunnableS43S1100000_16 aRunnableS43S1100000_16) {
        String str = aRunnableS43S1100000_16.s0;
        C0R8G c0r8g = (C0R8G) aRunnableS43S1100000_16.l1;
        if (!TextUtils.isEmpty(str)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentThread: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb));
            boolean zSaveTexDescToLocal = VEUtils.saveTexDescToLocal(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("saveBitmapToLocal isSuccess: ");
            sb2.append(zSaveTexDescToLocal);
            sb2.append(", COST: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1G59.LJIILJJIL(c1339120kqJ, "PhotoShoot", StringBuilderCache.release(sb2));
            new AObjectS496S0100000_16(c0r8g, 32);
        }
    }

    public ARunnableS43S1100000_16(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
