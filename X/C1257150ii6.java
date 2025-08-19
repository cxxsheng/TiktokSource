package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientExperimentValue;

@ABKey("live_init_anr_opt")
/* renamed from: X.0ii6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257150ii6 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "live_init_anr_opt", 31744, false) && !LandingPageClientExperimentValue.INSTANCE.getLiveAnrOpt()) {
            z = false;
        }
        LIZ = z;
    }
}
