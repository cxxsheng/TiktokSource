package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaAutoPlayManagerReal;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220080hkJ {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new SearchMediaAutoPlayManagerReal();
    }

    public static SearchMediaAutoPlayManagerReal LIZIZ(Context context) {
        FragmentActivity fragmentActivity;
        C1220100hkL c1220100hkL;
        if (context == null) {
            return null;
        }
        Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(context);
        if (!(activityByContext instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityByContext) == null || (c1220100hkL = (C1220100hkL) ViewModelProviders.of(fragmentActivity).get(C1220100hkL.class)) == null) {
            return null;
        }
        return c1220100hkL.a;
    }

    public static C0YSS LIZ(View itemView) {
        View view;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        SearchMediaAutoPlayManagerReal searchMediaAutoPlayManagerRealLIZIZ = LIZIZ(itemView.getContext());
        if (searchMediaAutoPlayManagerRealLIZIZ == null) {
            return null;
        }
        if ((itemView instanceof ViewGroup) && Intrinsics.areEqual(itemView.getTag(searchMediaAutoPlayManagerRealLIZIZ.LIZIZ), Boolean.TRUE)) {
            return searchMediaAutoPlayManagerRealLIZIZ.LIZ().get(itemView);
        }
        ViewParent parent = itemView.getParent();
        while (parent != null && (!(parent instanceof ViewGroup) || (view = (View) parent) == null || !Intrinsics.areEqual(view.getTag(searchMediaAutoPlayManagerRealLIZIZ.LIZIZ), Boolean.TRUE))) {
            parent = parent.getParent();
        }
        return searchMediaAutoPlayManagerRealLIZIZ.LIZ().get(parent);
    }

    public static void LIZJ(ViewGroup viewGroup, C0YSS manager) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(manager, "manager");
        SearchMediaAutoPlayManagerReal searchMediaAutoPlayManagerRealLIZIZ = LIZIZ(viewGroup.getContext());
        if (searchMediaAutoPlayManagerRealLIZIZ != null && !searchMediaAutoPlayManagerRealLIZIZ.LIZ().containsKey(viewGroup)) {
            searchMediaAutoPlayManagerRealLIZIZ.LIZ().put(viewGroup, manager);
            viewGroup.setTag(searchMediaAutoPlayManagerRealLIZIZ.LIZIZ, Boolean.TRUE);
        }
    }
}
