package X;

import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217910hgo {
    public static final boolean LIZ() {
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iLargeFontModeServiceLIZ, "getService(...)");
        if (iLargeFontModeServiceLIZ.getCurrentFontScale() >= FontMode.LargeFont115.getFontScale()) {
            return true;
        }
        return false;
    }
}
