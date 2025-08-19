package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("friends_tab_number_yellow_dot_count_reduce_settings")
/* renamed from: X.18Dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21290118Dg {
    public static final C21290018Df LIZ;

    static {
        C21290018Df c21290018Df = new C21290018Df(20, 5, 1);
        C21290018Df c21290018Df2 = (C21290018Df) SettingsManager.getInstance().getValueSafely("friends_tab_number_yellow_dot_count_reduce_settings", C21290018Df.class, c21290018Df);
        if (c21290018Df2 != null) {
            c21290018Df = c21290018Df2;
        }
        LIZ = c21290018Df;
    }
}
