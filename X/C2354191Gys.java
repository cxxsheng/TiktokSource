package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_notice_rule_config")
/* renamed from: X.1Gys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354191Gys {
    public static final C2354181Gyr LIZ;

    static {
        C2354181Gyr c2354181Gyr = new C2354181Gyr("^\\s|\\s$", "^[\\p{Punct}].*", ".*[\\p{Punct}]$", "(\\-|\\+|\\*|\\¥|\\#)?(([0-9]{1,})(\\.|\\,|\\/|\\*|\\-|\\:|\\+|\\-))?([0-9]{1,}(\\%|\\°C|\\°|s|km|m|kg)?)", ".*\\S{1,} $", "^ \\S{1,}.*");
        C2354181Gyr c2354181Gyr2 = (C2354181Gyr) SettingsManager.getInstance().getValueSafely("im_notice_rule_config", C2354181Gyr.class, c2354181Gyr);
        if (c2354181Gyr2 != null) {
            c2354181Gyr = c2354181Gyr2;
        }
        LIZ = c2354181Gyr;
    }
}
