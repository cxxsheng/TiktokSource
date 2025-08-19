package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330480kcN {
    @JvmStatic
    public static void LIZ(FragmentManager fm, ChallengeDetailParam param) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(param, "param");
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("challenge_detail_fragment_tag");
        if (fragmentFindFragmentByTag == null) {
            int i = ChallengeDetailFragment.U;
            fragmentFindFragmentByTag = new ChallengeDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("challenge_detail_param", param);
            fragmentFindFragmentByTag.setArguments(bundle);
        }
        fragmentFindFragmentByTag.setUserVisibleHint(true);
        fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, "challenge_detail_fragment_tag");
        fragmentTransactionBeginTransaction.commit();
    }
}
