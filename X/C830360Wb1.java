package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Wb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830360Wb1 {
    @JvmStatic
    public static DanmakuSettingPanel LIZ(FragmentManager fragmentManager, Aweme aweme, String str, String str2, String str3, String str4, Map map) {
        DanmakuSettingPanel danmakuSettingPanel;
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("DanmakuSettingPanel");
        }
        if (!(fragmentFindFragmentByTag instanceof DanmakuSettingPanel) || (danmakuSettingPanel = (DanmakuSettingPanel) fragmentFindFragmentByTag) == null) {
            danmakuSettingPanel = new DanmakuSettingPanel();
        }
        danmakuSettingPanel.aweme = aweme;
        danmakuSettingPanel.setEnterFrom(str);
        danmakuSettingPanel.setPreviousPage(str2);
        danmakuSettingPanel.setMAccountType(str4);
        try {
            if (!danmakuSettingPanel.isAdded() && fragmentManager != null) {
                danmakuSettingPanel.show(fragmentManager, "DanmakuSettingPanel");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.dan28", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        TrackUtils.LJIILL(aweme, str, str3, map, false);
        return danmakuSettingPanel;
    }
}
