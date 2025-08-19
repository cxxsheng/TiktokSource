package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.mute.mutebusiness.experiment.GuideToSetMuteExperiment;

@ABKey("mute_aweme_guidance_alert_show_time_opt")
/* renamed from: X.1CXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236151CXi {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C0HU0.LIZ && ((Boolean) GuideToSetMuteExperiment.LIZ.getValue()).booleanValue() && ABManager.getInstance().getBooleanValue(true, "mute_aweme_guidance_alert_show_time_opt", 31744, false)) {
            z = true;
        }
        LIZ = z;
    }
}
