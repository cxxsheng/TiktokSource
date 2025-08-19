package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("openplatform_im_auth_config")
/* renamed from: X.0FsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407970FsO {

    @Group
    public static final C407980FsP LIZ = new C407980FsP();

    public static C407980FsP LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C407980FsP c407980FsP = LIZ;
        C407980FsP c407980FsP2 = (C407980FsP) settingsManager.getValueSafely("openplatform_im_auth_config", C407980FsP.class, c407980FsP);
        if (c407980FsP2 != null) {
            return c407980FsP2;
        }
        return c407980FsP;
    }
}
