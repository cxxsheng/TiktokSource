package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.DuetPermissionDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TDF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TDF {
    @JvmStatic
    public static DuetPermissionDialog LIZ(FragmentManager fragmentManager, BaseShortVideoContext shortVideoContext, int i, Function1 dismissAction, Function1 closeBeforePanel) {
        DuetPermissionDialog duetPermissionDialog;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        Intrinsics.checkNotNullParameter(closeBeforePanel, "closeBeforePanel");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("DuetPermissionDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof DuetPermissionDialog) || (duetPermissionDialog = (DuetPermissionDialog) fragmentFindFragmentByTag) == null) {
            Bundle bundle = new Bundle();
            duetPermissionDialog = new DuetPermissionDialog();
            duetPermissionDialog.setArguments(bundle);
        }
        duetPermissionDialog.shortVideoContext = shortVideoContext;
        duetPermissionDialog.dismissAction = dismissAction;
        duetPermissionDialog.closeBeforePanel = closeBeforePanel;
        duetPermissionDialog.height = i;
        if (!duetPermissionDialog.isAdded() && fragmentManager != null) {
            duetPermissionDialog.show(fragmentManager, "DuetPermissionDialog");
        }
        return duetPermissionDialog;
    }
}
