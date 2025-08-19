package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.property.AIActivityThemeColorSaveToKeva;
import com.ss.android.ugc.gamora.recorder.aicreation.AIActivityThemeKeva;

/* renamed from: X.1CXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236181CXl {
    public static boolean LIZ;

    public static void LIZ(boolean z) {
        if (((Boolean) AIActivityThemeColorSaveToKeva.LIZ.getValue()).booleanValue()) {
            ((Keva) AIActivityThemeKeva.LIZ.getValue()).storeBoolean("ai_activity_theme_is_dark_mode", z);
        } else {
            LIZ = z;
        }
    }
}
