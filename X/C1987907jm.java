package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;

@ABKey("enable_watchlater_recommend")
/* renamed from: X.07jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987907jm {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = false;
        C1987807jl c1987807jl = new C1987807jl(0, 0);
        C1987807jl c1987807jl2 = (C1987807jl) ABManager.getInstance().getValueSafely(true, "enable_watchlater_recommend", 31744, C1987807jl.class, c1987807jl);
        if (c1987807jl2 != null) {
            c1987807jl = c1987807jl2;
        }
        if (c1987807jl.LIZIZ() == 1 && !WatchLaterPageOptExperiment.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (c1987807jl.LIZ() == 0 && z) {
            z2 = true;
        }
        LIZIZ = z2;
    }
}
