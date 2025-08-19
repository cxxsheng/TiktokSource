package X;

import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.0VvI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817450VvI {
    public static float LIZ(float f) {
        if (LargeFontModeService.LIZ().getHomepageZoomType() != 1) {
            return ViewZoomApiKt.LIZ(Float.valueOf(f));
        }
        return f;
    }
}
