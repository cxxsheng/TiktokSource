package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_text_once_view_setting")
/* renamed from: X.0MPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572150MPi {

    @Group
    public static final C572160MPj LIZ = new C572160MPj(4, 10, 1);

    public static C572160MPj LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C572160MPj c572160MPj = LIZ;
        C572160MPj c572160MPj2 = (C572160MPj) settingsManager.getValueSafely("im_text_once_view_setting", C572160MPj.class, c572160MPj);
        if (c572160MPj2 != null) {
            return c572160MPj2;
        }
        return c572160MPj;
    }
}
