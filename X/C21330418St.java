package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hp_lottie_repeat_config")
/* renamed from: X.18St, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21330418St {
    public static final C21330318Ss LIZ;

    static {
        C21330318Ss c21330318Ss = new C21330318Ss(null, null);
        C21330318Ss c21330318Ss2 = (C21330318Ss) SettingsManager.getInstance().getValueSafely("hp_lottie_repeat_config", C21330318Ss.class, c21330318Ss);
        if (c21330318Ss2 != null) {
            c21330318Ss = c21330318Ss2;
        }
        LIZ = c21330318Ss;
    }
}
