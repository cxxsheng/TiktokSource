package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("record_series_in_recommend")
/* renamed from: X.00Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C087500Ek {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("record_series_in_recommend", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
