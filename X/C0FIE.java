package X;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;

/* renamed from: X.0FIE, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIE {
    public static final long LIZ(double d) {
        return LJ((float) d, 4294967296L);
    }

    public static final long LIZIZ(float f) {
        return LJ(f, 4294967296L);
    }

    public static final long LIZJ(int i) {
        return LJ(i, 4294967296L);
    }

    public static final boolean LIZLLL(long j) {
        C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
        if ((j & EnvExperiment.HIGH_THREAD_COUNT_MASK) == 0) {
            return true;
        }
        return false;
    }

    public static final long LJ(float f, long j) {
        long jFloatToIntBits = j | (Float.floatToIntBits(f) & 4294967295L);
        C392090FIu[] c392090FIuArr = C0FIR.LIZIZ;
        return jFloatToIntBits;
    }
}
