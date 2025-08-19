package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19327610ch {
    @JvmStatic
    public static RecommendUserDialogFragment LIZ(RecommendList recommendList, String str, String str2, int i) {
        RecommendUserDialogFragment recommendUserDialogFragment = new RecommendUserDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("data", recommendList);
        bundle.putSerializable("enter_from", str);
        bundle.putSerializable("previous_page", str2);
        bundle.putInt("follow_from_pre", i);
        recommendUserDialogFragment.setArguments(bundle);
        return recommendUserDialogFragment;
    }

    @JvmStatic
    public static RecommendUserDialogFragment LIZIZ(FragmentManager fragmentManager, RecommendList data, String str, String str2, int i, String uniqueKey) {
        RecommendUserDialogFragment recommendUserDialogFragmentLIZ;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("RecommendUserDialogFragmentNew");
        if (!(fragmentFindFragmentByTag instanceof RecommendUserDialogFragment) || (recommendUserDialogFragmentLIZ = (RecommendUserDialogFragment) fragmentFindFragmentByTag) == null) {
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            recommendUserDialogFragmentLIZ = LIZ(data, str, str2, i);
            recommendUserDialogFragmentLIZ.mUniqueKey = uniqueKey;
        }
        if (!recommendUserDialogFragmentLIZ.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(recommendUserDialogFragmentLIZ, "RecommendUserDialogFragmentNew");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return recommendUserDialogFragmentLIZ;
    }
}
