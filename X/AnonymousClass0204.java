package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import kotlin.Lazy;

/* renamed from: X.0204, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0204 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        Lazy lazy = MusicKVUtils.LIZ;
        long jLongValue = ((Number) MusicKVUtils.LIZLLL("first_show_in_lifecycle_time", 0L)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iIntValue = ((Number) MusicKVUtils.LIZLLL("total_show_time_in_lifecycle", 0)).intValue();
        if (jCurrentTimeMillis - jLongValue >= C3239017i.LIZ().LIZ() * 86400000) {
            MusicKVUtils.LJI(0, "first_show_in_lifecycle_time");
            MusicKVUtils.LJI(0, "total_show_time_in_lifecycle");
            return true;
        }
        if (iIntValue >= C3239017i.LIZ().LIZIZ()) {
            return false;
        }
        return true;
    }
}
