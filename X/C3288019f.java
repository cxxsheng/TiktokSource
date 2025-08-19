package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("beautyme_download_opt_setting")
/* renamed from: X.019f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3288019f {
    public static final C357101Kc LIZ;

    static {
        C357101Kc c357101Kc = new C357101Kc("{\"modify_force\":0,\"segment_config\":{\"segment_mode\":1,\"thread_count\":6,\"url_balance\":2,\"ratio_segment\":1}}");
        C357101Kc c357101Kc2 = (C357101Kc) SettingsManager.getInstance().getValueSafely("beautyme_download_opt_setting", C357101Kc.class, c357101Kc);
        if (c357101Kc2 != null) {
            c357101Kc = c357101Kc2;
        }
        LIZ = c357101Kc;
    }
}
