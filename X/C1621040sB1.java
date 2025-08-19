package X;

import com.bytedance.android.live.room.api.experience.perf.LivePerfBizLevel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0sB1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621040sB1 {
    @JvmStatic
    public static LivePerfBizLevel LIZ(int i) {
        for (LivePerfBizLevel livePerfBizLevel : LivePerfBizLevel.values()) {
            if (livePerfBizLevel.getLevel() == i) {
                return livePerfBizLevel;
            }
        }
        return LivePerfBizLevel.Unknown;
    }
}
