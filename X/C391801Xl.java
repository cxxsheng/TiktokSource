package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aweme.hangout.settings.HangoutLandInLabelData;

@SettingsKey("hangout_land_in_label_config")
/* renamed from: X.01Xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C391801Xl {
    public static final HangoutLandInLabelData LIZ;

    static {
        HangoutLandInLabelData hangoutLandInLabelData = new HangoutLandInLabelData(7, 3, 5L, 15);
        HangoutLandInLabelData hangoutLandInLabelData2 = (HangoutLandInLabelData) SettingsManager.getInstance().getValueSafely("hangout_land_in_label_config", HangoutLandInLabelData.class, hangoutLandInLabelData);
        if (hangoutLandInLabelData2 != null) {
            hangoutLandInLabelData = hangoutLandInLabelData2;
        }
        LIZ = hangoutLandInLabelData;
    }
}
