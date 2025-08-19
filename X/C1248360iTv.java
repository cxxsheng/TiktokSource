package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248360iTv implements AutoCloseable {
    public final long a;
    public final String b;
    public long c;
    public final boolean d;

    public C1248360iTv() {
        this(null, false, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.b, Long.valueOf(this.c), Boolean.valueOf(this.d)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248360iTv) {
            return CheckNpe.checkEqual(((C1248360iTv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerfEvent:%s,%s,%s", LIZ());
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
        this.c = jCurrentTimeMillis;
        if (this.d || jCurrentTimeMillis > 1) {
            C1247720iSt c1247720iStLIZJ = C1247720iSt.LIZJ(jCurrentTimeMillis, this.b);
            Intrinsics.checkExpressionValueIsNotNull(c1247720iStLIZJ, "ApmEvent.createForPerf(methodName, methodTimeCost)");
            C1247580iSf.LIZIZ(c1247720iStLIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute ");
        sb.append(this.b);
        sb.append(" cost ");
        sb.append(this.c);
        C1247770iSy.LIZIZ("PerfEvent", StringBuilderCache.release(sb));
    }

    public C1248360iTv(String str) {
        this(str, true, 2);
    }

    public C1248360iTv(String str, boolean z, int i) {
        str = (i & 1) != 0 ? "" : str;
        z = (i & 4) != 0 ? false : z;
        this.b = str;
        this.c = 0L;
        this.d = z;
        this.a = System.currentTimeMillis();
    }
}
