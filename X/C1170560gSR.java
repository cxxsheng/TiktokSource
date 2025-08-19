package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.discover.absettings.SearchPresentContainerHeaderViewType;
import com.ss.android.ugc.aweme.search.helper.SearchPartShowCheckHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;

/* renamed from: X.0gSR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170560gSR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        if (((Number) SearchPresentContainerHeaderViewType.LIZ.getValue()).intValue() != -1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context == null) {
            return false;
        }
        Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityByContext) == null) {
            return false;
        }
        return LIZJ(C1168140gOX.LJIJJLI(fragmentActivity));
    }

    public static boolean LIZJ(SearchEnterParam searchEnterParam) {
        if ((searchEnterParam == null || searchEnterParam.isLife7Page() != 1) && LIZLLL() && searchEnterParam != null && searchEnterParam.getPageType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Context context) {
        SearchEnterParam searchEnterParam;
        if (!(context instanceof FragmentActivity)) {
            return false;
        }
        C1164630gIs c1164630gIs = (C1164630gIs) ViewModelProviders.of((FragmentActivity) context).get(C1164630gIs.class);
        if (c1164630gIs != null) {
            searchEnterParam = c1164630gIs.a;
        } else {
            searchEnterParam = null;
        }
        return SearchPartShowCheckHelper.INSTANCE.fromLife7Page(searchEnterParam);
    }
}
