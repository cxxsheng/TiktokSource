package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.ShareToDailyPermissionDialog;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TFF {
    @JvmStatic
    public static ShareToDailyPermissionDialog LIZ(FragmentManager fragmentManager, String topTitle, List dataList, Function1 onItemClick, int i, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(topTitle, "topTitle");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ShareToDailyPermissionDialog");
        if (fragmentFindFragmentByTag != null) {
            fragmentManager.getFragments().remove(fragmentFindFragmentByTag);
        }
        ShareToDailyPermissionDialog shareToDailyPermissionDialog = new ShareToDailyPermissionDialog();
        shareToDailyPermissionDialog.dataList = dataList;
        shareToDailyPermissionDialog.onItemClick = onItemClick;
        shareToDailyPermissionDialog.dismissAction = function1;
        shareToDailyPermissionDialog.closeBeforePanel = function12;
        shareToDailyPermissionDialog.height = i;
        shareToDailyPermissionDialog.topTitle = topTitle;
        try {
            shareToDailyPermissionDialog.show(fragmentManager, "ShareToDailyPermissionDialog");
            return shareToDailyPermissionDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sha163", "s", "java/lang/Exception", ProfileManager.VERSION);
            return shareToDailyPermissionDialog;
        }
    }
}
