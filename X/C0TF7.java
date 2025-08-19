package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.DanmakuPermissionDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TF7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TF7 {
    @JvmStatic
    public static DanmakuPermissionDialog LIZ(FragmentManager fragmentManager, BaseShortVideoContext shortVideoContext, String topTitle, Function3 onItemClick, int i, String enterFrom, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(topTitle, "topTitle");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ShareToDailyPermissionDialog");
        if (fragmentFindFragmentByTag != null) {
            fragmentManager.getFragments().remove(fragmentFindFragmentByTag);
        }
        DanmakuPermissionDialog danmakuPermissionDialog = new DanmakuPermissionDialog();
        danmakuPermissionDialog.shortVideoContext = shortVideoContext;
        danmakuPermissionDialog.enterFrom = enterFrom;
        danmakuPermissionDialog.onItemClick = onItemClick;
        danmakuPermissionDialog.dismissAction = function1;
        danmakuPermissionDialog.closeBeforePanel = function12;
        danmakuPermissionDialog.height = i;
        danmakuPermissionDialog.topTitle = topTitle;
        try {
            danmakuPermissionDialog.show(fragmentManager, "ShareToDailyPermissionDialog");
            return danmakuPermissionDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.dan35", "s", "java/lang/Exception", ProfileManager.VERSION);
            return danmakuPermissionDialog;
        }
    }
}
