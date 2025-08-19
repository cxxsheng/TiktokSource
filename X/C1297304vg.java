package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.JoinGroupGiftBottomDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1297304vg {
    @JvmStatic
    public static JoinGroupGiftBottomDialog LIZ(FragmentManager fragmentManager, String enterMethod) {
        JoinGroupGiftBottomDialog joinGroupGiftBottomDialog;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (fragmentManager == null) {
            return null;
        }
        JoinGroupGiftBottomDialog.enterMethod = enterMethod;
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("JoinGroupGiftBottomDialog");
        if (!(fragmentFindFragmentByTag instanceof JoinGroupGiftBottomDialog) || (joinGroupGiftBottomDialog = (JoinGroupGiftBottomDialog) fragmentFindFragmentByTag) == null) {
            joinGroupGiftBottomDialog = new JoinGroupGiftBottomDialog();
        }
        if (!joinGroupGiftBottomDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(joinGroupGiftBottomDialog, "JoinGroupGiftBottomDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return joinGroupGiftBottomDialog;
    }
}
