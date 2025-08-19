package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("comment_marketing_author_alert_settings")
/* renamed from: X.0dPX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053440dPX {
    public static final C1053430dPW LIZ;

    static {
        C1053430dPW c1053430dPW = new C1053430dPW();
        c1053430dPW.LIZJ();
        c1053430dPW.LIZLLL();
        C1053430dPW c1053430dPW2 = (C1053430dPW) SettingsManager.getInstance().getValueSafely("comment_marketing_author_alert_settings", C1053430dPW.class, c1053430dPW);
        if (c1053430dPW2 != null) {
            c1053430dPW = c1053430dPW2;
        }
        LIZ = c1053430dPW;
    }
}
