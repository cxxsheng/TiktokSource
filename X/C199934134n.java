package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feature.ab.PeriodicDataTrackerConfig;

@ABKey("periodic_data_tracker")
/* renamed from: X.134n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199934134n {
    public static final C199934134n LIZ = new C199934134n();
    public static PeriodicDataTrackerConfig LIZIZ;
    public static boolean LIZJ;

    public static PeriodicDataTrackerConfig LIZ() {
        if (!LIZJ) {
            LIZIZ = (PeriodicDataTrackerConfig) ABManager.getInstance().getValueSafely(true, "periodic_data_tracker", 31744, PeriodicDataTrackerConfig.class, null);
            LIZJ = true;
        }
        return LIZIZ;
    }
}
