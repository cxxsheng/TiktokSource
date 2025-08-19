package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyGrouponTrackParamsCheck;

@SettingsKey("nearby_groupon_track_params_check")
/* renamed from: X.0cQ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015350cQ6 {
    public static final NearbyGrouponTrackParamsCheck LIZ;

    static {
        NearbyGrouponTrackParamsCheck nearbyGrouponTrackParamsCheck = new NearbyGrouponTrackParamsCheck(null, false);
        NearbyGrouponTrackParamsCheck nearbyGrouponTrackParamsCheck2 = (NearbyGrouponTrackParamsCheck) SettingsManager.getInstance().getValueSafely("nearby_groupon_track_params_check", NearbyGrouponTrackParamsCheck.class, nearbyGrouponTrackParamsCheck);
        if (nearbyGrouponTrackParamsCheck2 != null) {
            nearbyGrouponTrackParamsCheck = nearbyGrouponTrackParamsCheck2;
        }
        LIZ = nearbyGrouponTrackParamsCheck;
    }
}
