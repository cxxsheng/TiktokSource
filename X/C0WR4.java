package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListPortraitPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0WR4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WR4 {
    public static void LIZ(FragmentManager fragmentManager, Aweme aweme, String str, String str2, String str3) {
        if (fragmentManager == null) {
            return;
        }
        DanmakuListPortraitPanel danmakuListPortraitPanel = new DanmakuListPortraitPanel();
        danmakuListPortraitPanel.aweme = aweme;
        danmakuListPortraitPanel.setEnterFrom(str);
        danmakuListPortraitPanel.setPreviousPage(str2);
        danmakuListPortraitPanel.setMAccountType(str3);
        try {
            if (!danmakuListPortraitPanel.isAdded()) {
                danmakuListPortraitPanel.show(fragmentManager, "DanmakuListPortraitPanel");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.dan27", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }
}
