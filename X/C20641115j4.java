package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;

/* renamed from: X.15j4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20641115j4 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static String LIZ(ColorEffectType colorEffectType) {
        int i = C20641615j9.LIZ[colorEffectType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "3";
                }
                return "2";
            }
            return ProfileManager.VERSION;
        }
        return "0";
    }
}
