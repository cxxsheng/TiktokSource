package com.bytedance.android.ec.monitor.duration;

import X.C0E5Q;
import X.C0E5R;
import X.C362560E3f;
import X.InterfaceC338530D8u;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.monitor.ReportDuration;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DurationMonitorManager implements C0E5Q {
    public static final Lazy<DurationMonitorManager> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(167));
    public final ConcurrentHashMap<String, InterfaceC338530D8u> LIZ = new ConcurrentHashMap<>();
    public C0E5R LIZIZ;

    @Override // X.C0E5Q
    public final C0E5R LIZ() {
        if (this.LIZIZ == null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.core.opt.monitor.ReportDuration").getMethod(MiPushClient.COMMAND_REGISTER, new Class[0]), null, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.mon.dur.dur2", "grdu", "java/lang/Exception", ProfileManager.VERSION);
                System.out.println((Object) ("Django >> [DurationMonitor]: reflect ReportDuration fail: " + e));
            }
        }
        return this.LIZIZ;
    }

    @Override // X.C0E5P
    public final void LIZIZ(ReportDuration reportDuration) {
        Intrinsics.checkNotNullParameter(reportDuration, "reportDuration");
        this.LIZIZ = reportDuration;
    }

    @Override // X.C0E5P
    public final InterfaceC338530D8u get(String monitorKey) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        return this.LIZ.get(monitorKey);
    }

    @Override // X.C0E5Q
    public final void remove(String monitorKey) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        this.LIZ.remove(monitorKey);
    }

    @Override // X.C0E5P
    public final String create(String business) throws Exception {
        Intrinsics.checkNotNullParameter(business, "business");
        if (ArraysKt___ArraysKt.contains(C362560E3f.LIZ, business)) {
            DurationMonitorImpl durationMonitorImpl = new DurationMonitorImpl(business);
            String strValueOf = String.valueOf(durationMonitorImpl.hashCode());
            this.LIZ.put(strValueOf, durationMonitorImpl);
            return strValueOf;
        }
        System.out.println((Object) "Django >> [DurationMonitor create]: no business name.");
        throw new Exception("");
    }
}
