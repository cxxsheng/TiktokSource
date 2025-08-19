package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074280dx9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object params, Context context, SearchResultParam searchResultParam) {
        String fromGroupId;
        SearchEnterParam searchEnterParam;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C870700Xyz.LJIIIIZZ(context)) {
            if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
                fromGroupId = searchEnterParam.getFromGroupId();
            } else {
                fromGroupId = null;
            }
            CommonUtilsKt.LJIL(params, "hashtag_from_group_id", fromGroupId);
        }
    }

    public static void LIZIZ(Object searchParams, Context context, SearchResultParam searchResultParam) {
        String searchFrom;
        SearchEnterParam searchEnterParam;
        C884030YfO c884030YfO;
        BottomBarConfig bottomBarConfigYk1;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        String fromGroupId = null;
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            if (!fragmentActivity.isDestroyed() && (c884030YfO = (C884030YfO) ViewModelProviders.of(fragmentActivity).get(C884030YfO.class)) != null && (bottomBarConfigYk1 = c884030YfO.Yk1()) != null) {
                CommonUtilsKt.LJIL(searchParams, "hashtag_id", bottomBarConfigYk1.getChallengeId());
                CommonUtilsKt.LJIL(searchParams, "hashtag_name", bottomBarConfigYk1.getTitle());
                CommonUtilsKt.LJIL(searchParams, "from_ugc_hashtag_bank", bottomBarConfigYk1.getFromUgcHashtagBank());
            }
        }
        if (searchResultParam != null) {
            searchFrom = searchResultParam.getSearchFrom();
        } else {
            searchFrom = null;
        }
        CommonUtilsKt.LJIL(searchParams, "enter_method", searchFrom);
        if (C870700Xyz.LJIIIIZZ(context)) {
            CommonUtilsKt.LJIL(searchParams, "from_ugc_hashtag_page", ProfileManager.VERSION);
            if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
                fromGroupId = searchEnterParam.getFromGroupId();
            }
            CommonUtilsKt.LJIL(searchParams, "hashtag_from_group_id", fromGroupId);
        }
    }
}
