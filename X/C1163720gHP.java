package X;

import android.content.Context;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLifeLargeFontExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMidPageFontModeExp;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gHP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163720gHP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ(context) && C21620319cc.LIZIZ.LIZIZ() == FeedFontMode.SCALE_130) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLIZJ = C1168140gOX.LIZJ(context);
        if (C1168140gOX.LJIILIIL(context)) {
            return ((Boolean) SearchLifeLargeFontExperiment.LIZ.getValue()).booleanValue();
        }
        if (SearchMidPageFontModeExp.LIZ() && !zLIZJ) {
            return true;
        }
        return false;
    }
}
