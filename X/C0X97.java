package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0X97, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X97 {
    @JvmStatic
    public static DanmakuPermissionPanel LIZ(String str, String str2, String str3, FragmentManager fragmentManager, String str4, int i, boolean z) {
        DanmakuPermissionPanel danmakuPermissionPanel;
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("DanmakuPermissionPanel");
        }
        if (!(fragmentFindFragmentByTag instanceof DanmakuPermissionPanel) || (danmakuPermissionPanel = (DanmakuPermissionPanel) fragmentFindFragmentByTag) == null) {
            danmakuPermissionPanel = new DanmakuPermissionPanel();
        }
        danmakuPermissionPanel.setTitleText(str4);
        danmakuPermissionPanel.setAwemeId(str);
        danmakuPermissionPanel.setEnterFrom(str2);
        danmakuPermissionPanel.setEnterMethod(str3);
        danmakuPermissionPanel.setSelectedIndex(Integer.valueOf(i));
        danmakuPermissionPanel.setDisableChange(Boolean.valueOf(z));
        if (fragmentManager != null) {
            try {
                if (!danmakuPermissionPanel.isAdded()) {
                    danmakuPermissionPanel.show(fragmentManager, "DanmakuPermissionPanel");
                }
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.dan21", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_danmaku_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanPermissionClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        return danmakuPermissionPanel;
    }
}
