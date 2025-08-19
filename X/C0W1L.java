package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;

/* renamed from: X.0W1L, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W1L {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "afd_search_by_mobile", 31744, false);
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    static {
        C0W1O c0w1o = C0W1P.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0W1O c0w1o2 = C0W1P.LIZ;
        C0W1O c0w1o3 = (C0W1O) settingsManager.getValueSafely("afd_search_by_mobile_text_config", C0W1O.class, c0w1o2);
        if (c0w1o3 == null) {
            c0w1o3 = c0w1o2;
        }
        LIZIZ = c0w1o3.LIZJ();
        C0W1O c0w1o4 = (C0W1O) SettingsManager.getInstance().getValueSafely("afd_search_by_mobile_text_config", C0W1O.class, c0w1o2);
        if (c0w1o4 != null) {
            c0w1o2 = c0w1o4;
        }
        LIZJ = c0w1o2.LIZIZ();
        String str = "";
        String stringValue = ABManager.getInstance().getStringValue(true, "afd_find_friends_search_hint", 31744, "");
        if (stringValue == null) {
            stringValue = "";
        }
        LIZLLL = stringValue;
        String stringValue2 = ABManager.getInstance().getStringValue(true, "afd_search_by_mobile_sug_text", 31744, "");
        if (stringValue2 != null) {
            str = stringValue2;
        }
        LJ = str;
    }
}
