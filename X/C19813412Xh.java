package X;

import Y.ACallableS426S0100000_39;
import android.view.View;
import android.view.ViewParent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.panel.DmtFixFullVideoBlackIssueSetting;
import com.ss.android.ugc.aweme.feed.panel.MaxParentNumbersToCount;
import com.ss.android.ugc.aweme.feed.panel.ReportIssueSetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.12Xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19813412Xh {
    public final long LIZ;

    static {
        new Object() { // from class: X.12Xi
        };
    }

    public C19813412Xh() {
        DmtFixFullVideoBlackIssueSetting.LIZ.getClass();
        this.LIZ = ((Number) DmtFixFullVideoBlackIssueSetting.LIZIZ.getValue()).longValue();
    }

    public static void LIZ(View view) {
        try {
            view.requestLayout();
            ViewParent parent = view.getParent();
            int i = 0;
            while (parent != null && i < ((Number) MaxParentNumbersToCount.LIZ.getValue()).intValue()) {
                LIZIZ(parent);
                parent = parent.getParent();
                CrashlyticsWrapper.log(3, "VideoViewBlackSolver", "process:" + parent);
                i++;
            }
            CrashlyticsWrapper.log(4, "VideoViewBlackSolver", "final process Number:" + i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.vid234", "dorea1fix", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public static void LIZIZ(ViewParent viewParent) {
        if (!viewParent.isLayoutRequested()) {
            viewParent.requestLayout();
            if (((Boolean) ReportIssueSetting.LIZ.getValue()).booleanValue()) {
                Task.callInBackground(new ACallableS426S0100000_39(viewParent, 1));
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("maybe incorrect view:");
            sb.append(viewParent);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("forceViewRequestLayout:");
            sb2.append(strRelease);
            CrashlyticsWrapper.log(4, "VideoViewBlackSolver", StringBuilderCache.release(sb2));
        }
    }
}
