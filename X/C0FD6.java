package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.ULong;

/* renamed from: X.0FD6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FD6 {
    public static final C0FD6 LIZLLL = new C0FD6(C0FB9.LIZLLL(EnvExperiment.NORMAL_THREAD_COUNT_MASK), C0EYM.LIZIZ, 0.0f);
    public final long LIZ;
    public final long LIZIZ;
    public final float LIZJ;

    public final int hashCode() {
        long j = this.LIZ;
        int i = C0FBA.LJIIIIZZ;
        return (((ULong.m2052hashCodeimpl(j) * 31) + C0EYM.LJFF(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Shadow(color=");
        sb.append((Object) C0FBA.LJII(this.LIZ));
        sb.append(", offset=");
        sb.append((Object) C0EYM.LJIIIZ(this.LIZIZ));
        sb.append(", blurRadius=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FD6)) {
            return false;
        }
        long j = this.LIZ;
        C0FD6 c0fd6 = (C0FD6) obj;
        long j2 = c0fd6.LIZ;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && C0EYM.LIZIZ(this.LIZIZ, c0fd6.LIZIZ) && this.LIZJ == c0fd6.LIZJ) {
            return true;
        }
        return false;
    }

    public C0FD6(long j, long j2, float f) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = f;
    }
}
