package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5J, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L5J {
    public static final void LIZ(AmeSSActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(activity.getWindow(), 1024);
        activity.showCustomToastStatusBar();
        try {
            StatusBarUtils.setTransparent(activity);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ui.sys25", "con31stabar", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ToolUtils.isFlyme()) {
            StatusBarUtils.setTranslucent(activity);
        }
    }
}
