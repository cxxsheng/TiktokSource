package X;

import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16R8, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16R8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LynxInitConfig lynxInitConfig) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(lynxInitConfig, "lynxInitConfig");
        if (AnonymousClass0979.LIZ()) {
            lynxInitConfig.setFontScaleEnable(Boolean.TRUE);
            float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
            if (fontScale >= 1.15f) {
                fValueOf = Float.valueOf(1.15f);
            } else {
                fValueOf = Float.valueOf(fontScale);
            }
            lynxInitConfig.setFontScale(fValueOf);
        }
    }
}
