package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.backflow.textcode.ImageTokenShareDialogV2;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;

/* renamed from: X.15na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20669115na {
    public static void LIZ(Activity activity, TokenShareDialogParams tokenShareDialogParams) {
        FragmentActivity fragmentActivity;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            ImageTokenShareDialogV2.Companion.getClass();
            Bundle bundle = new Bundle();
            if (tokenShareDialogParams != null) {
                bundle.putSerializable("dialog_param", tokenShareDialogParams);
            }
            ImageTokenShareDialogV2 imageTokenShareDialogV2 = new ImageTokenShareDialogV2();
            imageTokenShareDialogV2.setArguments(bundle);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(imageTokenShareDialogV2, "TextTokenShareDialogV2");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
