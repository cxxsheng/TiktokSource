package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0RLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698530RLk {
    public static float LIZIZ() {
        float fontScale;
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILargeFontModeService.class));
        if (iLargeFontModeService != null && (fontMode = iLargeFontModeService.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
            if (fontScale > 1.15f) {
                fontScale = 1.15f;
            }
        } else {
            fontScale = 1.0f;
        }
        return LIZ(12.0f) * fontScale;
    }

    public static final int LIZ(float f) {
        return (int) ((f * C2268221DjV.LIZIZ().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
