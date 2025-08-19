package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("music_share_to_story_anchor_config")
/* renamed from: X.0kp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338400kp9 {

    @Group(isDefault = true)
    public static final C1337900koL LIZ = new C1337900koL();

    public static C1337900koL LIZ() {
        return (C1337900koL) SettingsManager.getInstance().getValueSafely("music_share_to_story_anchor_config", C1337900koL.class, LIZ);
    }
}
