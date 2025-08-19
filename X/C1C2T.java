package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C2T, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C2T {
    public final long LIZ;
    public final long LIZIZ;
    public final Function1<Long, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final boolean LJ;

    public C1C2T() {
        this(0L, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C2T)) {
            return false;
        }
        C1C2T c1c2t = (C1C2T) obj;
        return this.LIZ == c1c2t.LIZ && this.LIZIZ == c1c2t.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1c2t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c2t.LIZLLL) && this.LJ == c1c2t.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Function1<Long, Unit> function1 = this.LIZJ;
        int iHashCode = (i2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZLLL;
        return ((iHashCode + (function0 != null ? function0.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDownConfig(mills=");
        sb.append(this.LIZ);
        sb.append(", interval=");
        sb.append(this.LIZIZ);
        sb.append(", onTick=");
        sb.append(this.LIZJ);
        sb.append(", onFinish=");
        sb.append(this.LIZLLL);
        sb.append(", forceDisabled=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1C2T(long j, Function0 function0, int i) {
        long j2;
        Function0 function02 = function0;
        long j3 = (i & 1) != 0 ? 5000L : j;
        if ((i & 2) != 0) {
            j2 = 1000;
        } else {
            j2 = 0;
        }
        this(j3, j2, null, (i & 8) != 0 ? null : function02, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1C2T(long j, long j2, Function1<? super Long, Unit> function1, Function0<Unit> function0, boolean z) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = function1;
        this.LIZLLL = function0;
        this.LJ = z;
    }
}
