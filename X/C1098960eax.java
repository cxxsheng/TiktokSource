package X;

import androidx.core.view.ViewCompat;
import com.bytedance.ies.cutsame.prepare.FeatureConfig;
import com.bytedance.ies.cutsame.prepare.VECompileBpsConfig;
import com.bytedance.ies.cutsame.prepare.VEConfig;
import com.ss.android.vesdk.VEVideoEncodeSettings;

/* renamed from: X.0eax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098960eax {
    public static VEConfig LIZ = new VEConfig(true, 30, 35, new VECompileBpsConfig(ViewCompat.MEASURED_STATE_TOO_SMALL, 10485760, false), 10000000, "high", new FeatureConfig(40, 3686400));

    public static VEVideoEncodeSettings.ENCODE_PROFILE LIZ() {
        String strLIZJ = LIZ.LIZJ();
        int iHashCode = strLIZJ.hashCode();
        if (iHashCode != 3016401) {
            if (iHashCode != 3202466) {
                if (iHashCode == 3343801 && strLIZJ.equals("main")) {
                    return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_MAIN;
                }
            } else if (strLIZJ.equals("high")) {
                return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_HIGH;
            }
        } else if (strLIZJ.equals("base")) {
            return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE;
        }
        return VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
    }
}
