package X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.PopularRecommendImageExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchClickRecomOptExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.ext.PopularRecommendCardStyle;
import com.ss.android.ugc.aweme.search.abtest.experiment.ColorConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.StyleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YiH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885820YiH {
    public static boolean LIZIZ() {
        if (PopularRecommendImageExp.LIZ().LJ() != 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZIZ() || SearchClickRecomOptExp.LIZ().LIZLLL() == 1) {
            return false;
        }
        return true;
    }

    public static int LIZLLL() {
        if (LIZJ()) {
            return SearchClickRecomOptExp.LIZ().LIZLLL();
        }
        return 1;
    }

    public static void LIZ(TextView title) {
        Intrinsics.checkNotNullParameter(title, "title");
        C1199890hDk.LIZJ(title, title.getContext().getString(R.string.__res_0x7f1177d5), title.getContext().getString(R.string.__res_0x7f1173bb));
    }

    public static void LJ(TextView title) {
        String light;
        Integer numValueOf;
        String dark;
        Intrinsics.checkNotNullParameter(title, "title");
        StyleConfig styleConfig = PopularRecommendCardStyle.LIZ;
        float titleTextSize = styleConfig.getTitleTextSize();
        title.setTextSize(titleTextSize);
        C885050Yh2.LIZJ((int) titleTextSize, title);
        if (styleConfig.getTitleTextBold() == 1) {
            title.setTypeface(Typeface.defaultFromStyle(1));
        } else {
            title.setTypeface(Typeface.defaultFromStyle(0));
        }
        Context context = title.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (C0Z8X.LIZ(context)) {
            ColorConfig titleTextColor = styleConfig.getTitleTextColor();
            if (titleTextColor != null && (dark = titleTextColor.getDark()) != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(dark));
            } else {
                return;
            }
        } else {
            ColorConfig titleTextColor2 = styleConfig.getTitleTextColor();
            if (titleTextColor2 == null || (light = titleTextColor2.getLight()) == null) {
                return;
            } else {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(light));
            }
        }
        if (numValueOf != null) {
            title.setTextColor(numValueOf.intValue());
        }
    }
}
