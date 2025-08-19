package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.bigcard.widget.RecommendWebViewDialog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.054b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13346054b {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, Bundle bundle) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Fragment recommendWebViewDialog = null;
        if (fragmentManager != null) {
            recommendWebViewDialog = fragmentManager.findFragmentByTag("RecommendWebViewDialog");
        }
        if (!(recommendWebViewDialog instanceof RecommendWebViewDialog) || recommendWebViewDialog == null) {
            recommendWebViewDialog = new RecommendWebViewDialog();
        }
        if (bundle != null) {
            recommendWebViewDialog.setArguments(bundle);
        }
        if (!recommendWebViewDialog.isAdded() && fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.add(recommendWebViewDialog, "RecommendWebViewDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
