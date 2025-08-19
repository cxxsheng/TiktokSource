package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeHostDialogFragment;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330470kcM {
    @JvmStatic
    public static ChallengeHostDialogFragment LIZ(FragmentActivity activity, ChallengeDetailParam param, FragmentManager fragmentManager) {
        ChallengeHostDialogFragment challengeHostDialogFragment;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (param.isCommerce()) {
            CommerceChallengeServiceImpl.LJJ().LJIL(param.getCid());
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ChallengeHostDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof ChallengeHostDialogFragment) || (challengeHostDialogFragment = (ChallengeHostDialogFragment) fragmentFindFragmentByTag) == null) {
            challengeHostDialogFragment = new ChallengeHostDialogFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("challenge_detail_param", param);
        challengeHostDialogFragment.setArguments(bundle);
        if (!challengeHostDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(challengeHostDialogFragment, "ChallengeHostDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return challengeHostDialogFragment;
    }
}
