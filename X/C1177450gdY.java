package X;

import android.content.Context;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundGradientConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchHeaderBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultAnimationBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchResultHeaderBackgroundConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177450gdY {
    public static final boolean LJIIJJI(BackgroundGradientConfig backgroundGradientConfig) {
        if (backgroundGradientConfig != null && backgroundGradientConfig.getStartColor() != null && backgroundGradientConfig.getCenterColor() != null && backgroundGradientConfig.getEndColor() != null) {
            return true;
        }
        return false;
    }

    public static final BackgroundColorConfig LIZ(SearchHeaderBackgroundConfig searchHeaderBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchHeaderBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchHeaderBackgroundConfig.getBackgroundColorConfigDark();
        }
        return searchHeaderBackgroundConfig.getBackgroundColorConfigLight();
    }

    public static final BackgroundColorConfig LIZIZ(SearchResultBackgroundConfig searchResultBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchResultBackgroundConfig.getBackgroundColorConfigDark();
        }
        return searchResultBackgroundConfig.getBackgroundColorConfigLight();
    }

    public static final BackgroundColorConfig LIZJ(SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultHeaderBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchResultHeaderBackgroundConfig.getBackgroundColorConfigDark();
        }
        return searchResultHeaderBackgroundConfig.getBackgroundColorConfigLight();
    }

    public static final BackgroundGradientConfig LIZLLL(SearchHeaderBackgroundConfig searchHeaderBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchHeaderBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchHeaderBackgroundConfig.getBackgroundGradientConfigDark();
        }
        return searchHeaderBackgroundConfig.getBackgroundGradientConfigLight();
    }

    public static final BackgroundGradientConfig LJ(SearchResultBackgroundConfig searchResultBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchResultBackgroundConfig.getBackgroundGradientConfigDark();
        }
        return searchResultBackgroundConfig.getBackgroundGradientConfigLight();
    }

    public static final BackgroundGradientConfig LJFF(SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultHeaderBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchResultHeaderBackgroundConfig.getBackgroundGradientConfigDark();
        }
        return searchResultHeaderBackgroundConfig.getBackgroundGradientConfigLight();
    }

    public static final BackgroundImageConfig LJI(SearchHeaderBackgroundConfig searchHeaderBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchHeaderBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchHeaderBackgroundConfig.getBackgroundImageConfigDark();
        }
        return searchHeaderBackgroundConfig.getBackgroundImageConfigLight();
    }

    public static final BackgroundImageConfig LJII(SearchResultBackgroundConfig searchResultBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchResultBackgroundConfig.getBackgroundImageConfigDark();
        }
        return searchResultBackgroundConfig.getBackgroundImageConfigLight();
    }

    public static final BackgroundImageConfig LJIIIIZZ(SearchResultHeaderBackgroundConfig searchResultHeaderBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultHeaderBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            return searchResultHeaderBackgroundConfig.getBackgroundImageConfigDark();
        }
        return searchResultHeaderBackgroundConfig.getBackgroundImageConfigLight();
    }

    public static final BackgroundGradientConfig LJIIIZ(SearchResultAnimationBackgroundConfig searchResultAnimationBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultAnimationBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            BackgroundGradientConfig darkMaskConfig = searchResultAnimationBackgroundConfig.getDarkMaskConfig();
            if (darkMaskConfig == null) {
                BackgroundGradientConfig backgroundGradientConfig = new BackgroundGradientConfig();
                backgroundGradientConfig.setStartColor("#000F0F0F");
                backgroundGradientConfig.setEndColor("#0F0F0F");
                return backgroundGradientConfig;
            }
            return darkMaskConfig;
        }
        BackgroundGradientConfig lightMaskConfig = searchResultAnimationBackgroundConfig.getLightMaskConfig();
        if (lightMaskConfig != null) {
            return lightMaskConfig;
        }
        BackgroundGradientConfig backgroundGradientConfig2 = new BackgroundGradientConfig();
        backgroundGradientConfig2.setStartColor("#00F8F8F8");
        backgroundGradientConfig2.setEndColor("#F8F8F8");
        return backgroundGradientConfig2;
    }

    public static final BackgroundGradientConfig LJIIJ(SearchResultBackgroundConfig searchResultBackgroundConfig, Context context) {
        Intrinsics.checkNotNullParameter(searchResultBackgroundConfig, "<this>");
        if (C0Z8X.LIZ(context)) {
            BackgroundGradientConfig darkMaskConfig = searchResultBackgroundConfig.getDarkMaskConfig();
            if (darkMaskConfig == null) {
                BackgroundGradientConfig backgroundGradientConfig = new BackgroundGradientConfig();
                backgroundGradientConfig.setStartColor("#000F0F0F");
                backgroundGradientConfig.setEndColor("#0F0F0F");
                return backgroundGradientConfig;
            }
            return darkMaskConfig;
        }
        BackgroundGradientConfig lightMaskConfig = searchResultBackgroundConfig.getLightMaskConfig();
        if (lightMaskConfig != null) {
            return lightMaskConfig;
        }
        BackgroundGradientConfig backgroundGradientConfig2 = new BackgroundGradientConfig();
        backgroundGradientConfig2.setStartColor("#00F8F8F8");
        backgroundGradientConfig2.setEndColor("#F8F8F8");
        return backgroundGradientConfig2;
    }
}
