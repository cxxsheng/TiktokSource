package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.bigcard.widget.RecommendUserOptionDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0eRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093200eRf {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, Function0 function0, Function1 function1, Function1 function12, Function0 function02, User user) {
        Fragment recommendUserOptionDialog;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            recommendUserOptionDialog = fragmentManager.findFragmentByTag("RecommendUserOptionDialog");
        } else {
            recommendUserOptionDialog = null;
        }
        if (!(recommendUserOptionDialog instanceof RecommendUserOptionDialog) || recommendUserOptionDialog == null) {
            recommendUserOptionDialog = new RecommendUserOptionDialog(function0, function1, function12, function02, user, null, "", "", "", "");
        }
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("RecommendWebViewDialog");
        }
        if (!recommendUserOptionDialog.isAdded()) {
            if ((fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible()) && fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(recommendUserOptionDialog, "RecommendUserOptionDialog");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }
}
