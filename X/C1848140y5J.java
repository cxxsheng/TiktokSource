package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848140y5J {
    public static void LIZ(FragmentActivity activity, BasicFastReplyAdapter iFastReplyAdapter) {
        ImFastReplyFragment imFastReplyFragment;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(iFastReplyAdapter, "iFastReplyAdapter");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str = ImFastReplyFragment.TAG;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (!(fragmentFindFragmentByTag instanceof ImFastReplyFragment) || (imFastReplyFragment = (ImFastReplyFragment) fragmentFindFragmentByTag) == null) {
            imFastReplyFragment = new ImFastReplyFragment();
        }
        imFastReplyFragment.setAdapter(iFastReplyAdapter);
        if (!imFastReplyFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(imFastReplyFragment, str);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        iFastReplyAdapter.LJIILLIIL();
    }
}
