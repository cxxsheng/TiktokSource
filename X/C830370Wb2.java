package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuLandscapeSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Wb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830370Wb2 {
    @JvmStatic
    public static DanmakuLandscapeSettingPanel LIZ(FragmentManager fragmentManager, Aweme aweme, String str, String str2, String str3, Function0 function0) {
        Fragment fragmentFindFragmentByTag;
        DanmakuLandscapeSettingPanel danmakuLandscapeSettingPanel;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("DanLandscapeSetPanel");
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (!(fragmentFindFragmentByTag instanceof DanmakuLandscapeSettingPanel) || (danmakuLandscapeSettingPanel = (DanmakuLandscapeSettingPanel) fragmentFindFragmentByTag) == null) {
            danmakuLandscapeSettingPanel = new DanmakuLandscapeSettingPanel();
        }
        danmakuLandscapeSettingPanel.aweme = aweme;
        danmakuLandscapeSettingPanel.setEnterFrom(str);
        danmakuLandscapeSettingPanel.setPreviousPage(str2);
        danmakuLandscapeSettingPanel.dismissListener = function0;
        try {
            if (!danmakuLandscapeSettingPanel.isAdded() && fragmentManager != null) {
                danmakuLandscapeSettingPanel.show(fragmentManager, "DanLandscapeSetPanel");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.dan19", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        TrackUtils.LJIILL(aweme, str, str3, null, true);
        return danmakuLandscapeSettingPanel;
    }
}
