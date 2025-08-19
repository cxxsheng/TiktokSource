package X;

import android.view.View;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLChannelBigFontModelExp;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.1BG0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BG0 {
    public static final boolean LIZ() {
        if (MLChannelBigFontModelExp.LIZJ && LargeFontModeService.LIZ().isLargeFontMode()) {
            return true;
        }
        return false;
    }

    public static final void LIZIZ(View view) {
        if (LIZ() && view != null) {
            ViewZoomApiKt.LIZJ(view, 1.15f, 1.0f, NoZoomStrategy.NO_VIEW_ZOOM, true, 8);
        }
    }
}
