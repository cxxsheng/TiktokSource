package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iaa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252490iaa {
    public final int LIZ;
    public long LIZIZ;
    public final Function0<Unit> LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final Function1<Long, Unit> LJFF;
    public boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1252490iaa)) {
            return false;
        }
        C1252490iaa c1252490iaa = (C1252490iaa) obj;
        return this.LIZ == c1252490iaa.LIZ && this.LIZIZ == c1252490iaa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1252490iaa.LIZJ) && this.LIZLLL == c1252490iaa.LIZLLL && this.LJ == c1252490iaa.LJ && Intrinsics.areEqual(this.LJFF, c1252490iaa.LJFF) && this.LJI == c1252490iaa.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int iHashCode = (((((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Function1<Long, Unit> function1 = this.LJFF;
        return ((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimerEventObserver(id=");
        sb.append(this.LIZ);
        sb.append(", delay=");
        sb.append(this.LIZIZ);
        sb.append(", onTimerEvent=");
        sb.append(this.LIZJ);
        sb.append(", lifetime=");
        sb.append(this.LIZLLL);
        sb.append(", cycle=");
        sb.append(this.LJ);
        sb.append(", onTimerReset=");
        sb.append(this.LJFF);
        sb.append(", emited=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1252490iaa(int i, long j, Function0<Unit> onTimerEvent, int i2, boolean z, Function1<? super Long, Unit> function1, boolean z2) {
        Intrinsics.checkNotNullParameter(onTimerEvent, "onTimerEvent");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = onTimerEvent;
        this.LIZLLL = i2;
        this.LJ = z;
        this.LJFF = function1;
        this.LJI = z2;
    }

    public /* synthetic */ C1252490iaa(int i, long j, Function0 function0, int i2, boolean z, Function1 function1, int i3) {
        this(i, j, (Function0<Unit>) function0, (i3 & 8) != 0 ? 1 : i2, (i3 & 16) != 0 ? false : z, (Function1<? super Long, Unit>) ((i3 & 32) != 0 ? null : function1), false);
    }
}
