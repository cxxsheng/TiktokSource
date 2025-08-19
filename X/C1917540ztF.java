package X;

import com.bytedance.locallife.dito.host.ui.SkinMode;

/* renamed from: X.0ztF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917540ztF {
    public static final SkinMode LIZ(int i) {
        SkinMode skinMode = SkinMode.FORCE_WHITE;
        if (i != skinMode.getMode()) {
            SkinMode skinMode2 = SkinMode.FORCE_NIGHT;
            if (i != skinMode2.getMode()) {
                return SkinMode.AUTO_SKIN;
            }
            return skinMode2;
        }
        return skinMode;
    }
}
