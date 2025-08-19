package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935290aKy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C935410aLA livePowerBattery) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(livePowerBattery, "livePowerBattery");
        try {
            if (livePowerBattery.LJI != -1 && livePowerBattery.LJII != -1 && livePowerBattery.LIZIZ != -1 && livePowerBattery.LJ != -1) {
                HashMap map = new HashMap();
                long j = livePowerBattery.LJII - livePowerBattery.LJI;
                long j2 = livePowerBattery.LIZIZ - livePowerBattery.LJ;
                map.put("duration", String.valueOf(j));
                map.put("total_battery_power", String.valueOf(j2));
                map.put("start_battery_level", String.valueOf(livePowerBattery.LIZLLL));
                map.put("start_battery_power", String.valueOf(livePowerBattery.LIZIZ));
                map.put("start_battery_origin_power", String.valueOf(livePowerBattery.LIZJ));
                map.put("end_battery_power", String.valueOf(livePowerBattery.LJ));
                map.put("end_battery_origin_power", String.valueOf(livePowerBattery.LJFF));
                String strValueOf = "0";
                if (!livePowerBattery.LIZ) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("is_anchor", obj);
                if (!livePowerBattery.LJIIIIZZ) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                map.put("has_charged", obj2);
                if (j != 0) {
                    strValueOf = String.valueOf((j2 / j) * 1000);
                }
                map.put("per_second_battery_power", strValueOf);
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_power", map, C274780Aj3.class, C1777606qx.class);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pe.bat13.rep1.LivePowerReporter", "reportPowerInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
