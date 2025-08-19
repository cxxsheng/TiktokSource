package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.IMGreetOptionDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0eRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093210eRg {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, Function2 function2, User user) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Fragment iMGreetOptionDialog = null;
        if (fragmentManager != null) {
            iMGreetOptionDialog = fragmentManager.findFragmentByTag("RecommendUserOptionDialog");
        }
        if (!(iMGreetOptionDialog instanceof IMGreetOptionDialog) || iMGreetOptionDialog == null) {
            iMGreetOptionDialog = new IMGreetOptionDialog(function2, user, null, "", "", "", "");
        }
        if (!iMGreetOptionDialog.isAdded() && fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(iMGreetOptionDialog, "RecommendUserOptionDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
