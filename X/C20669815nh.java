package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.backflow.textcode.TextTokenShareDialogV2;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;

/* renamed from: X.15nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20669815nh {
    public static void LIZ(Activity activity, TokenShareDialogParams tokenShareDialogParams) {
        FragmentActivity fragmentActivity;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            TextTokenShareDialogV2.Companion.getClass();
            Bundle bundle = new Bundle();
            if (tokenShareDialogParams != null) {
                bundle.putSerializable("dialog_param", tokenShareDialogParams);
            }
            TextTokenShareDialogV2 textTokenShareDialogV2 = new TextTokenShareDialogV2();
            textTokenShareDialogV2.setArguments(bundle);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(textTokenShareDialogV2, "TextTokenShareDialogV2");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
