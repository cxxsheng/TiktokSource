package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROO {
    public final Effect LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ROO)) {
            return false;
        }
        C0ROO c0roo = (C0ROO) obj;
        return Intrinsics.areEqual(this.LIZ, c0roo.LIZ) && this.LIZIZ == c0roo.LIZIZ && this.LIZJ == c0roo.LIZJ;
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = effect == null ? 0 : effect.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PropClickUserView(effect=");
        sb.append(this.LIZ);
        sb.append(", timeStamp=");
        sb.append(this.LIZIZ);
        sb.append(", currentTimeMillis=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ROO(Effect effect) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = effect;
        this.LIZIZ = jElapsedRealtime;
        this.LIZJ = jCurrentTimeMillis;
        this.LIZLLL = -1;
    }
}
