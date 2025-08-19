package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_reply_wqhd_keyboard_height_config")
/* renamed from: X.1EHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283051EHs {
    public static final C2283041EHr LIZ;

    static {
        C2283041EHr c2283041EHr = new C2283041EHr();
        c2283041EHr.LIZLLL();
        c2283041EHr.LJ();
        c2283041EHr.LJFF();
        C2283041EHr c2283041EHr2 = (C2283041EHr) SettingsManager.getInstance().getValueSafely("im_reply_wqhd_keyboard_height_config", C2283041EHr.class, c2283041EHr);
        if (c2283041EHr2 != null) {
            c2283041EHr = c2283041EHr2;
        }
        LIZ = c2283041EHr;
    }
}
