package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.search.activity.ShopSearchResultActivity;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610000NpT {
    public static void LIZ(FragmentActivity activity, ECShopSearchParam searchParam, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        Intent intent = new Intent(activity, (Class<?>) ShopSearchResultActivity.class);
        intent.putExtra("search_param", searchParam);
        intent.putExtra("source_btm_token", str);
        intent.putExtra("is_from_search_activity", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 1);
        activity.overridePendingTransition(0, 0);
    }
}
