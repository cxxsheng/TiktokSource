package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.dcard.DCardStats;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011970cKe {
    public static void LIZ(String awemeId, DCardStats stats) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(stats, "stats");
        try {
            stats.setAwemeId(awemeId);
            DCardStats.repo.storeString(awemeId, GsonUtil.getGson().toJson(stats));
            DCardStats.allStats.put(awemeId, stats);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.dca5", "u", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.d("DCardStats", "Failed to update stats: " + th);
        }
    }
}
