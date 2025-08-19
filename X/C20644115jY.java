package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.system.SystemFontStatus;

/* renamed from: X.15jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20644115jY {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZIZ() {
        if (SystemFontStatus.LIZJ() >= 1.3f) {
            return LIZ(SystemFontStatus.LIZJ(), LargeFontModeService.LIZ().getFontMode().getSpecialScale());
        }
        return LargeFontModeService.LIZ().getFontMode().getSpecialScale();
    }

    public static float LIZ(float f, float f2) {
        int intValue = ABManager.getInstance().getIntValue(true, "large_font_scale_classify_from", 31744, 0);
        if (intValue != 1) {
            if (intValue == 2) {
                if (f > 1.375d) {
                    return 1.5f;
                }
                return 1.3f;
            }
            return f2;
        }
        double d = f;
        if (d > 1.375d) {
            if (d <= 1.525d) {
                return 1.45f;
            }
            return 1.6f;
        }
        return 1.3f;
    }
}
