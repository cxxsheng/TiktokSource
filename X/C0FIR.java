package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;

/* renamed from: X.0FIR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIR {
    public static final C392090FIu[] LIZIZ = {new C392090FIu(0), new C392090FIu(4294967296L), new C392090FIu(8589934592L)};
    public static final long LIZJ = C0FIE.LJ(Float.NaN, 0);
    public final long LIZ;

    public static final boolean LIZ(long j, long j2) {
        return j == j2;
    }

    public static int LIZLLL(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public final int hashCode() {
        return LIZLLL(this.LIZ);
    }

    public final String toString() {
        return LJ(this.LIZ);
    }

    public /* synthetic */ C0FIR(long j) {
        this.LIZ = j;
    }

    public static final float LIZJ(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long LIZIZ(long j) {
        return LIZIZ[(int) ((j & EnvExperiment.HIGH_THREAD_COUNT_MASK) >>> 32)].LIZ;
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C0FIR) || j != ((C0FIR) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LJ(long j) {
        long jLIZIZ = LIZIZ(j);
        if (C392090FIu.LIZ(jLIZIZ, 0L)) {
            return "Unspecified";
        }
        if (C392090FIu.LIZ(jLIZIZ, 4294967296L)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ(j));
            sb.append(".sp");
            return StringBuilderCache.release(sb);
        }
        if (C392090FIu.LIZ(jLIZIZ, 8589934592L)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZJ(j));
            sb2.append(".em");
            return StringBuilderCache.release(sb2);
        }
        return "Invalid";
    }
}
