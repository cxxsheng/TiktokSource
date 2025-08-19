package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListLandscapePanel;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0WOZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOZ {
    public static void LIZ(FragmentActivity fragmentActivity, Aweme aweme, String str) {
        FragmentManager supportFragmentManager;
        DanmakuBlockingWordsListLandscapePanel danmakuBlockingWordsListLandscapePanel = new DanmakuBlockingWordsListLandscapePanel();
        danmakuBlockingWordsListLandscapePanel.aweme = aweme;
        danmakuBlockingWordsListLandscapePanel.enterFrom = str;
        if (fragmentActivity != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        try {
            if (!danmakuBlockingWordsListLandscapePanel.isAdded() && supportFragmentManager != null) {
                danmakuBlockingWordsListLandscapePanel.show(supportFragmentManager, "DanmakuListPortraitPanel");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.dan29", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }
}
