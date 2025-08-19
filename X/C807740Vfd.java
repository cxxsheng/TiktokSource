package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("music_mini_luna_config")
/* renamed from: X.0Vfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807740Vfd {
    public static final C2189971Aga LIZ = new C2189971Aga();

    public static C2189971Aga LIZ() {
        C2189971Aga c2189971Aga = (C2189971Aga) SettingsManager.getInstance().getValueSafely("music_mini_luna_config", C2189971Aga.class, null);
        if (c2189971Aga == null) {
            return LIZ;
        }
        return c2189971Aga;
    }
}
