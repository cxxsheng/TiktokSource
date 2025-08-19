package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;

/* renamed from: X.1BP3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BP3 {
    public static long LIZ = -1;
    public static boolean LIZIZ;

    public static boolean LIZIZ() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        if (C2208461BOv.LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() throws JSONException {
        long jLongValue;
        Long lLIZJ;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastFetchFinishTime=");
        sb.append(LIZ);
        c806920VeJ.LIZLLL("HomeDataRenewManager", StringBuilderCache.release(sb));
        if (LIZ <= 0) {
            C1BP7.LIZLLL.LJIIIZ(5, null, false);
            return false;
        }
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        long jLIZ = C2208461BOv.LIZ();
        if (jLIZ > 0) {
            C450201iL c450201iLLIZ = C450101iK.LIZ();
            if (c450201iLLIZ != null && (lLIZJ = c450201iLLIZ.LIZJ()) != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 1800;
            }
            if (jLIZ < jLongValue) {
                jLIZ = jLongValue;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("interval=");
        sb2.append(jLIZ);
        c806920VeJ.LIZLLL("HomeDataRenewManager", StringBuilderCache.release(sb2));
        if (jLIZ <= 0) {
            return false;
        }
        long j = 1000;
        long j2 = LIZ / j;
        long jCurrentTimeMillis = System.currentTimeMillis() / j;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("lastTime=");
        sb3.append(j2);
        sb3.append(", now=");
        sb3.append(jCurrentTimeMillis);
        sb3.append(", interval=");
        sb3.append(jLIZ);
        c806920VeJ.LIZLLL("HomeDataRenewManager", StringBuilderCache.release(sb3));
        if (jCurrentTimeMillis - j2 <= jLIZ) {
            C1BP7.LIZLLL.LJIIIZ(5, null, false);
            return false;
        }
        return true;
    }
}
