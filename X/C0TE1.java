package X;

import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TE1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TE1 {
    @JvmStatic
    public static PublishSettingPanel LIZ(FragmentManager fragmentManager, List publishSettingList, String enterType, boolean z, int i, BaseShortVideoContext shortVideoContext, PopupWindow.OnDismissListener onDismissListener) {
        Fragment fragmentFindFragmentById;
        C0TH7 c0th7;
        PublishSettingPanel publishSettingPanel;
        Intrinsics.checkNotNullParameter(publishSettingList, "publishSettingList");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentById = fragmentManager.findFragmentById(R.id.hkp);
        } else {
            fragmentFindFragmentById = null;
        }
        if (fragmentFindFragmentById instanceof C0TH7) {
            c0th7 = (C0TH7) fragmentFindFragmentById;
        } else {
            c0th7 = null;
        }
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("PublishAdvancedSettingPanel");
        }
        if (!(fragmentFindFragmentByTag instanceof PublishSettingPanel) || (publishSettingPanel = (PublishSettingPanel) fragmentFindFragmentByTag) == null) {
            publishSettingPanel = new PublishSettingPanel();
            publishSettingPanel.shortVideoContext = shortVideoContext;
            publishSettingPanel.videoPublishFragment = c0th7;
            publishSettingPanel.publishSettingList = publishSettingPanel.filterList(z, publishSettingList);
            publishSettingPanel.isFromEditPage = z;
            publishSettingPanel.enterType = enterType;
            publishSettingPanel.lastDialogHeight = i;
            publishSettingPanel.onClickCancelListener = onDismissListener;
        }
        try {
            if (!publishSettingPanel.isAdded() && fragmentManager != null) {
                publishSettingPanel.show(fragmentManager, "PublishAdvancedSettingPanel");
                return publishSettingPanel;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.pub29", "s", "java/lang/Exception", ProfileManager.VERSION);
        }
        return publishSettingPanel;
    }
}
