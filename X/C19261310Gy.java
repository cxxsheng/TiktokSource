package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.router.SmartRouter;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19261310Gy {
    public static final void LIZJ(C19261210Gx c19261210Gx) {
        List<Fragment> fragments;
        List listFilterNotNull;
        Fragment fragment;
        FragmentManager childFragmentManager;
        List<Fragment> fragments2;
        List listFilterNotNull2;
        Intrinsics.checkNotNullParameter(c19261210Gx, "<this>");
        FragmentManager fragmentManager = c19261210Gx.getFragmentManager();
        String string = null;
        if (fragmentManager != null && (fragments = fragmentManager.getFragments()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(fragments)) != null && (fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull(listFilterNotNull)) != null && ((!(fragment instanceof C19261210Gx) || ((childFragmentManager = c19261210Gx.getChildFragmentManager()) != null && (fragments2 = childFragmentManager.getFragments()) != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(fragments2)) != null && (fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull(listFilterNotNull2)) != null)) && (fragment instanceof FavoritesSubFragmentVideoList) && ((FavoritesSubFragmentVideoList) fragment).onBackPress())) {
            return;
        }
        FragmentManager fragmentManager2 = c19261210Gx.getFragmentManager();
        if (fragmentManager2 != null && fragmentManager2.getBackStackEntryCount() > 1) {
            FragmentManager fragmentManager3 = c19261210Gx.getFragmentManager();
            if (fragmentManager3 != null) {
                fragmentManager3.popBackStack();
                return;
            }
            return;
        }
        if (C19274310Ly.LIZ()) {
            Bundle arguments = c19261210Gx.getArguments();
            if (arguments != null) {
                string = arguments.getString("enter_from");
            }
            if (Intrinsics.areEqual(string, AppWidgetKey.MY_COLLECTION_WIDGET.getValue())) {
                FragmentActivity activity = c19261210Gx.getActivity();
                if (ActivityStack.getPreviousActivity() == null && activity != null) {
                    SmartRouter.buildRoute(activity, "aweme://land_tab?tabid=homepage_hot").open();
                }
            }
        }
        FragmentActivity activity2 = c19261210Gx.getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    public static final FavoritesSubFragmentVideoList LIZ(C19261210Gx c19261210Gx, FavoritesFolderInfo favoritesFolderInfo, long j, Bundle bundle, boolean z) {
        ActionsOnFavoritesVideos actionsOnFavoritesVideos;
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(c19261210Gx, "<this>");
        if (favoritesFolderInfo == null && j == 0) {
            actionsOnFavoritesVideos = ActionsOnFavoritesVideos.ACTION_VIEW_ALL_FAVORITES_VIDEOS;
        } else {
            actionsOnFavoritesVideos = ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY;
        }
        FragmentActivity activity = c19261210Gx.getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        FavoritesSubFragmentVideoList favoritesSubFragmentVideoListLIZ = C19260810Gt.LIZ(j, favoritesFolderInfo, actionsOnFavoritesVideos, stringExtra, bundle, 480);
        FragmentTransaction fragmentTransactionBeginTransaction = c19261210Gx.getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.ib0, favoritesSubFragmentVideoListLIZ, "FFFVideoList");
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(null);
        }
        fragmentTransactionBeginTransaction.commit();
        return favoritesSubFragmentVideoListLIZ;
    }
}
