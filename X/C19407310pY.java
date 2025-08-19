package X;

import com.ss.android.ugc.aweme.friends.utils.LargeFontUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;

/* renamed from: X.10pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19407310pY {
    public static final int LIZ(int i) {
        float fLIZ;
        float fontScale = FontMode.StandardFont100.getFontScale();
        float fontScale2 = FontMode.LargeFont130.getFontScale();
        float fLIZ2 = LargeFontUtils.LIZ();
        if (fontScale <= fLIZ2 && fLIZ2 <= fontScale2) {
            fLIZ = LargeFontUtils.LIZ();
        } else {
            fLIZ = 1.0f;
        }
        return (int) (i * fLIZ);
    }
}
