package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("luna_download_bar")
/* renamed from: X.0vxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766660vxt {
    public static final C19815212Xz LIZ;

    @Group(isDefault = true)
    public static final C19815212Xz LIZIZ;

    static {
        C19815212Xz c19815212Xz = new C19815212Xz();
        LIZ = c19815212Xz;
        LIZIZ = c19815212Xz;
    }

    public static C19815212Xz LIZ() {
        C19815212Xz c19815212Xz = (C19815212Xz) SettingsManager.getInstance().getValueSafely("luna_download_bar", C19815212Xz.class, LIZIZ);
        if (c19815212Xz == null) {
            return LIZ;
        }
        return c19815212Xz;
    }
}
