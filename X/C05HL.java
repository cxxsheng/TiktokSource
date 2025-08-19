package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSmartSwitchIntroductionPanel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05HL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05HL {
    public static void LIZ(FragmentManager fm) {
        DialogFragment danmakuSmartSwitchIntroductionPanel;
        Intrinsics.checkNotNullParameter(fm, "fm");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("DanmakuSmartSwitchIntroductionPanel");
        if (!(fragmentFindFragmentByTag instanceof DanmakuSmartSwitchIntroductionPanel) || (danmakuSmartSwitchIntroductionPanel = (DialogFragment) fragmentFindFragmentByTag) == null) {
            danmakuSmartSwitchIntroductionPanel = new DanmakuSmartSwitchIntroductionPanel();
        }
        try {
            if (!danmakuSmartSwitchIntroductionPanel.isAdded()) {
                danmakuSmartSwitchIntroductionPanel.show(fm, "DanmakuSmartSwitchIntroductionPanel");
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.dan18", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
