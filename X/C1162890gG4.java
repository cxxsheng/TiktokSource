package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.absettings.SearchMiddleSupportMultiTabsExp;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchMiddlePageInfo;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162890gG4 {
    public static String LIZIZ(Context context) {
        FragmentActivity fragmentActivity;
        SearchMiddlePageInfo searchMiddlePageInfoRl1;
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
        if (searchIntermediateViewModelLIZIZ == null || (searchMiddlePageInfoRl1 = searchIntermediateViewModelLIZIZ.rl1()) == null) {
            return null;
        }
        return searchMiddlePageInfoRl1.LIZ();
    }

    public static boolean LIZJ(Context context) {
        FragmentActivity fragmentActivity;
        if (SearchMiddleSupportMultiTabsExp.LIZ() && C1168140gOX.LJIIJ(context)) {
            SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            companion.getClass();
            SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
            if (searchIntermediateViewModelLIZIZ != null && searchIntermediateViewModelLIZIZ.rl1() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(Context context, BaseSearchMobEvent baseSearchMobEvent) {
        String enterPage;
        if (context == null || !LIZJ(context)) {
            return;
        }
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        String strLIZIZ = LIZIZ(context);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        C0ZDI c0zdi = C1163810gHY.LIZ.get(strLIZIZ);
        if (c0zdi != null && (enterPage = c0zdi.getEnterPage()) != null) {
            baseSearchMobEvent.LIZLLL("trending_position", enterPage);
        }
    }

    public static void LIZLLL(SearchResultParam param, Context context, String fromSearchScene) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(fromSearchScene, "fromSearchScene");
        if (context == null) {
            return;
        }
        String targetType = null;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || !LIZJ(context)) {
            return;
        }
        SearchIntermediateViewModel.Companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        String strLIZIZ = LIZIZ(context);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        C0ZDI c0zdi = C1163810gHY.LIZ.get(strLIZIZ);
        if (c0zdi != null) {
            targetType = c0zdi.getTargetType();
        }
        if (Intrinsics.areEqual(fromSearchScene, "normal_search")) {
            int iNl1 = searchIntermediateViewModelLIZIZ.nl1();
            int iIntValue = searchIntermediateViewModelLIZIZ.ml1().getSecond().intValue();
            if ((iIntValue == 1 || (iIntValue == 2 && iNl1 != 0)) && !TextUtils.isEmpty(targetType)) {
                param.targetTab = targetType;
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(fromSearchScene, "sug")) {
            if (searchIntermediateViewModelLIZIZ.nl1() != 1 || TextUtils.isEmpty(targetType)) {
                return;
            }
            param.targetTab = targetType;
            return;
        }
        if (!Intrinsics.areEqual(fromSearchScene, "voi")) {
            return;
        }
        int iNl12 = searchIntermediateViewModelLIZIZ.nl1();
        int iIntValue2 = searchIntermediateViewModelLIZIZ.ml1().getSecond().intValue();
        if ((iIntValue2 != 1 && (iIntValue2 != 2 || iNl12 == 0)) || TextUtils.isEmpty(targetType)) {
            return;
        }
        param.targetTab = targetType;
    }
}
