package X;

import android.app.Activity;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g2H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154340g2H extends C1154370g2K {
    public int a;
    public final ArrayList<Integer> b = new ArrayList<>();

    public final void LIZ() {
        boolean z;
        String str;
        try {
            StringBuilder sb = new StringBuilder("polaris_has_screen: ");
            if (this.a > 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C1160410gC4.LIZJ("LuckyMonitor", sb.toString());
            if (this.a > 0) {
                str = "true";
            } else {
                str = "false";
            }
            Npth.addTag("polaris_has_screen", str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mon.HasPolarisTagDetector", "updateHasPolarisScreenTag", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if ((activity instanceof InterfaceC1154390g2M) || ((activity instanceof AbsBulletContainerActivity) && Intrinsics.areEqual(((AbsBulletContainerActivity) activity).getBid(), C1155410g40.b.getBid()))) {
            this.a--;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ILuckyCatPage onActivityDestroyed, currentCnt = ");
            sb.append(this.a);
            C1160410gC4.LIZJ("LuckyMonitor", StringBuilderCache.release(sb));
            LIZ();
        }
        if (this.b.contains(Integer.valueOf(activity.hashCode()))) {
            this.b.remove(Integer.valueOf(activity.hashCode()));
        }
    }

    @Override // X.C1154370g2K, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if ((activity instanceof AbsBulletContainerActivity) && Intrinsics.areEqual(((AbsBulletContainerActivity) activity).getBid(), C1155410g40.b.getBid()) && !this.b.contains(Integer.valueOf(activity.hashCode()))) {
            this.b.add(Integer.valueOf(activity.hashCode()));
            this.a++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ILuckyCatPage onActivityCreated, currentCnt = ");
            sb.append(this.a);
            C1160410gC4.LIZJ("LuckyMonitor", StringBuilderCache.release(sb));
            LIZ();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof InterfaceC1154390g2M) {
            this.a++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ILuckyCatPage onActivityCreated, currentCnt = ");
            sb.append(this.a);
            C1160410gC4.LIZJ("LuckyMonitor", StringBuilderCache.release(sb));
            LIZ();
        }
    }
}
