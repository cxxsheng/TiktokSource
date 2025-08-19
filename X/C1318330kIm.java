package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.specact.f2.FestivalF2Impl;

/* renamed from: X.0kIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318330kIm {
    public static boolean LIZLLL() {
        if (!LIZIZ() && !LIZJ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        FragmentActivity fragmentActivity;
        try {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                return FestivalF2Impl.LJ().LIZLLL(fragmentActivity);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.avo.ant10", "ispin2popsho5", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return false;
        }
    }

    public static boolean LIZIZ() {
        if (!ComplianceServiceProvider.antiAddictionService().LJJJJL()) {
            C1317300kH7.LIZ.getClass();
            C1671020tTd value = C1317300kH7.LIZIZ.getValue();
            if (value == null || !value.LIZIZ) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZJ() {
        boolean zLIZJ;
        if (ComplianceServiceProvider.antiAddictionService().LJJIJL()) {
            return true;
        }
        if (TimingCloseActivity.o) {
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb.LIZ();
            C1318850kJc c1318850kJc = c1317600kHb.LJJIL;
            if (c1318850kJc != null) {
                zLIZJ = c1318850kJc.LIZJ();
            } else {
                zLIZJ = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前正在展示 定时关闭页面，其是否需要参与避让 ");
            sb.append(zLIZJ);
            C1316930kGW.LJ(StringBuilderCache.release(sb));
            return zLIZJ;
        }
        return false;
    }
}
