package Y;

import X.C1231970i3U;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class ARunnableS8S0210000_27 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final void run$1(ARunnableS8S0210000_27 aRunnableS8S0210000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS8S0210000_27.l0;
        List list = (List) aRunnableS8S0210000_27.l1;
        boolean z = aRunnableS8S0210000_27.z2;
        c1231970i3U.getClass();
        c1231970i3U.LLLLLLLLL(new ArrayList(list), z);
    }

    public static final void run$0(ARunnableS8S0210000_27 aRunnableS8S0210000_27) {
        C1231970i3U c1231970i3U = (C1231970i3U) aRunnableS8S0210000_27.l0;
        List<Aweme> list = (List) aRunnableS8S0210000_27.l1;
        boolean z = aRunnableS8S0210000_27.z2;
        c1231970i3U.getClass();
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(c1231970i3U.f3106t.getLooper())) {
            c1231970i3U.LLLLLLLLL(list, z);
        } else {
            c1231970i3U.f3106t.post(new ARunnableS8S0210000_27(c1231970i3U, list, z, 1));
        }
    }

    public ARunnableS8S0210000_27(C1231970i3U c1231970i3U, List list, boolean z, int i) {
        this.$t = i;
        this.l0 = c1231970i3U;
        this.l1 = list;
        this.z2 = z;
    }
}
