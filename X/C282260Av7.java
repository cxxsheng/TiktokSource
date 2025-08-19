package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.performance.degrade.ability.LivePerformanceScheduleStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Av7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282260Av7 implements InterfaceC282230Av4 {
    public static boolean c;
    public static final C282260Av7 a = new C282260Av7();
    public static LivePerformanceScheduleStrategy b = LivePerformanceScheduleStrategy.ORIGIN;
    public static final HashMap<String, InterfaceC282270Av8> d = new HashMap<>();

    public static boolean LIZ() {
        if (!c || b != LivePerformanceScheduleStrategy.FORBIDDEN) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC282230Av4
    public final boolean onLevelChange(int i) {
        if (i < 0) {
            LIZJ(LivePerformanceScheduleStrategy.FORBIDDEN);
            return true;
        }
        LIZJ(LivePerformanceScheduleStrategy.ORIGIN);
        return true;
    }

    public static void LIZJ(LivePerformanceScheduleStrategy livePerformanceScheduleStrategy) {
        if (!c || b == livePerformanceScheduleStrategy) {
            return;
        }
        if (livePerformanceScheduleStrategy == LivePerformanceScheduleStrategy.FORBIDDEN) {
            InterfaceC282270Av8 interfaceC282270Av8 = d.get("gpu_monitor_schedule_ability");
            if (interfaceC282270Av8 != null) {
                interfaceC282270Av8.LIZ();
            }
            ALogger.d("LivePerformanceScheduleAtomicAbility", "GpuMonitor:forbidden");
        }
        b = livePerformanceScheduleStrategy;
    }

    @Override // X.InterfaceC282200Av1
    public final void onPropertyChange(Map<String, ? extends Object> property) {
        String str;
        Intrinsics.checkNotNullParameter(property, "property");
        try {
            Object obj = property.get("gpu_monitor_schedule_ability");
            if (obj == null || !(obj instanceof String)) {
                obj = null;
            }
            if ((obj instanceof String) && (str = (String) obj) != null) {
                c = Intrinsics.areEqual(str, ProfileManager.VERSION);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pe.deg.abi.LivePerformanceScheduleAtomicAbility", "onPropertyChange", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
