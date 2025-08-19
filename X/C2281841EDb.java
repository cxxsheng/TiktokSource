package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hot_music_chart")
/* renamed from: X.1EDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2281841EDb {

    @Group(isDefault = true)
    public static final C2281851EDc LIZ = new C2281851EDc();

    public static C2281851EDc LIZ() {
        C2281851EDc c2281851EDc = (C2281851EDc) SettingsManager.getInstance().getValueSafely("hot_music_chart", C2281851EDc.class, LIZ);
        if (c2281851EDc == null) {
            return new C2281851EDc();
        }
        return c2281851EDc;
    }
}
