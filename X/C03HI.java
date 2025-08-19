package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("AWEUGCFeedTransParamsConfig")
/* renamed from: X.03HI, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03HI {
    public static final C03HH LIZ;

    static {
        C03HH c03hh = new C03HH(null, null);
        C03HH c03hh2 = (C03HH) SettingsManager.getInstance().getValueSafely("AWEUGCFeedTransParamsConfig", C03HH.class, c03hh);
        if (c03hh2 != null) {
            c03hh = c03hh2;
        }
        LIZ = c03hh;
    }
}
