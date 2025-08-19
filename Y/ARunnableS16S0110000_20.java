package Y;

import X.C0WOV;
import X.C1273370j8G;
import X.C1273390j8I;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ARunnableS16S0110000_20 implements Runnable {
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

    public static final void run$0(ARunnableS16S0110000_20 aRunnableS16S0110000_20) {
        boolean z = aRunnableS16S0110000_20.z1;
        C0WOV.LIZIZ().execute(new ARunnableS16S0110000_20((Fragment) aRunnableS16S0110000_20.l0, z, 1));
    }

    public static final void run$1(ARunnableS16S0110000_20 aRunnableS16S0110000_20) {
        FragmentActivity activity;
        boolean z = aRunnableS16S0110000_20.z1;
        Fragment fragmentLIZ = (Fragment) aRunnableS16S0110000_20.l0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1273370j8G.LIZ.getClass();
        C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
        if (c1273390j8ILIZIZ != null) {
            if (z && (activity = fragmentLIZ.getActivity()) != null && activity.getSupportFragmentManager() != null && (activity.getSupportFragmentManager() == null || (fragmentLIZ = C0WOV.LIZ(activity.getSupportFragmentManager().getFragments())) != null)) {
                c1273390j8ILIZIZ.LIZIZ(fragmentLIZ.getActivity(), fragmentLIZ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FragmentManagerLancet#setUserVisibleHint cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public ARunnableS16S0110000_20(Fragment fragment, boolean z, int i) {
        this.$t = i;
        this.z1 = z;
        this.l0 = fragment;
    }
}
