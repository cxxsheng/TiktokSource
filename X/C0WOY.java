package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0WOY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOY {
    public static void LIZ(Aweme aweme, FragmentManager fragmentManager, String str) {
        if (fragmentManager == null) {
            return;
        }
        DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel = new DanmakuBlockingWordsListPortraitPanel();
        danmakuBlockingWordsListPortraitPanel.aweme = aweme;
        danmakuBlockingWordsListPortraitPanel.enterFrom = str;
        try {
            if (!danmakuBlockingWordsListPortraitPanel.isAdded()) {
                danmakuBlockingWordsListPortraitPanel.show(fragmentManager, "DanmakuBlockingWordsListPortraitPanel");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.dan24", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }
}
