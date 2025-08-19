package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887530Yl2 {
    public static final int LIZLLL() {
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            return 4;
        }
        return 8;
    }

    public static final int LJ() {
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            return 4;
        }
        return 16;
    }

    public static final int LJFF() {
        if (DoubleColumnExperienceOptimize.LIZJ()) {
            return (int) 4.0f;
        }
        return 8;
    }

    public static final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060113);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary);
    }

    public static final int LIZJ(SearchCardUiInfo searchCardUiInfo) {
        Integer marginStart;
        if (searchCardUiInfo != null && (marginStart = searchCardUiInfo.getMarginStart()) != null) {
            return marginStart.intValue();
        }
        return LJFF();
    }

    public static final void LJII(View view, SearchCardUiInfo searchCardUiInfo) {
        int iLJFF;
        Integer marginEnd;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                layoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
            }
            int iLIZJ = LIZJ(searchCardUiInfo);
            if (searchCardUiInfo != null && (marginEnd = searchCardUiInfo.getMarginEnd()) != null) {
                iLJFF = marginEnd.intValue();
            } else {
                iLJFF = LJFF();
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins((int) C938603ev.LIZ(iLIZJ), marginLayoutParams.topMargin, (int) C938603ev.LIZ(iLJFF), 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static int LIZIZ(SearchCardUiInfo searchCardUiInfo, SearchBackgroundConfig searchBackgroundConfig) {
        float fLIZ;
        int i = 0;
        if (searchBackgroundConfig != null && searchCardUiInfo != null && searchCardUiInfo.isInRectangleBackground() == 1) {
            if ((true ^ SearchIterationCodeSettings.LIZIZ("fix_lynx_card_width_margin")) && DoubleColumnExperienceOptimize.LIZJ()) {
                fLIZ = C901003Xh.LIZ(4.0f);
            } else {
                fLIZ = C938603ev.LIZ(8);
            }
            i = (int) fLIZ;
        }
        if (SearchUiQualityUpgradeHelper.LIZLLL(null) && SearchUiQualityUpgradeHelper.LJI(null, searchCardUiInfo) && DoubleColumnExperienceOptimize.LIZJ()) {
            return (int) C901003Xh.LIZ(4.0f);
        }
        return i;
    }

    public static final void LJI(View view, SearchCardUiInfo searchCardUiInfo) {
        Integer cardCornerType;
        if (searchCardUiInfo != null && (cardCornerType = searchCardUiInfo.getCardCornerType()) != null) {
            if (cardCornerType.intValue() == 1) {
                C0YN2.LJIIJ(view, LJ(), true, true, false, false);
                return;
            }
            if (cardCornerType.intValue() == 2) {
                C0YN2.LJIIJ(view, LJ(), false, false, true, true);
            } else if (cardCornerType.intValue() == 3) {
                C0YN2.LJIIJ(view, LJ(), true, true, true, true);
            } else {
                if (cardCornerType.intValue() != 0) {
                    return;
                }
                C0YN2.LJIIJ(view, LJ(), false, false, false, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0591  */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIIIZZ(android.view.View r20, int r21, com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r22, com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig r23, X.C0YYE r24, X.C887520Yl1 r25, boolean r26, boolean r27, java.lang.String r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C887530Yl2.LJIIIIZZ(android.view.View, int, com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo, com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig, X.0YYE, X.0Yl1, boolean, boolean, java.lang.String, boolean):void");
    }
}
