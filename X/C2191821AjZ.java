package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("music_playlist_anchor_detail")
/* renamed from: X.1AjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191821AjZ {
    public static final C2192831AlC LIZ;

    @Group(isDefault = true)
    public static final C2192831AlC LIZIZ;

    static {
        C2192831AlC c2192831AlC = new C2192831AlC();
        LIZ = c2192831AlC;
        LIZIZ = c2192831AlC;
    }

    public static C2192831AlC LIZ() {
        C2192831AlC c2192831AlC = (C2192831AlC) SettingsManager.getInstance().getValueSafely("music_playlist_anchor_detail", C2192831AlC.class, LIZIZ);
        if (c2192831AlC == null) {
            return LIZ;
        }
        return c2192831AlC;
    }
}
