package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;

@ABKey("search_life_video_anchor_style_fix")
/* renamed from: X.0XlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862230XlK {
    public static final boolean LIZ;

    public static boolean LIZ() {
        if (LIZ && SearchUiQualityNativeCardExperiment.LIZ()) {
            return true;
        }
        return false;
    }

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_life_video_anchor_style_fix", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
