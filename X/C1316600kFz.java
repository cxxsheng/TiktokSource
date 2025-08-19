package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316600kFz {
    public static C1316590kFy LIZ;
    public static long LIZIZ;
    public static int LIZJ;

    public static int LIZ() {
        AntiAddictionNoticeComponent.a.getClass();
        C1316870kGQ c1316870kGQ = AntiAddictionNoticeComponent.i.LJII;
        c1316870kGQ.getClass();
        int iLIZ = C855730Xaq.LIZJ.LIZ(0, c1316870kGQ.LIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【睡觉提醒-稍后提醒】用户设置的提醒间隔: ");
        sb.append(iLIZ);
        C1316930kGW.LJ(StringBuilderCache.release(sb));
        if (iLIZ <= 0) {
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            c1317600kHb.LIZ();
            C1317660kHh c1317660kHh = c1317600kHb.LJJIIZI;
            if (c1317660kHh != null) {
                return c1317660kHh.LIZLLL();
            }
            return 10;
        }
        return iLIZ;
    }

    public static void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset by: ");
        sb.append(scene);
        ALog.i("SleepRemindLaterManager", StringBuilderCache.release(sb));
        LIZ = null;
        LIZIZ = 0L;
        LIZJ = 0;
    }
}
