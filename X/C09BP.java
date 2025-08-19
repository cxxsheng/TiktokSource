package X;

import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.09BP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09BP {
    public static int LIZ(float f) {
        boolean z;
        float fDp2px;
        float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
        if (1.1f <= fontScale && fontScale <= 1.2f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fDp2px = DuxUnitExtensionKt.dp2px(f * 1.15f);
        } else if (1.25f <= fontScale && fontScale <= 1.35f) {
            fDp2px = DuxUnitExtensionKt.dp2px(f * 1.15f);
        } else {
            fDp2px = DuxUnitExtensionKt.dp2px(f);
        }
        return (int) fDp2px;
    }
}
