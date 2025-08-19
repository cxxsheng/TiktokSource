package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.task.expression.CheckFailStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979010bTU {
    public final boolean LIZ;
    public final CheckFailStrategy LIZIZ;
    public final String LIZJ;

    public C979010bTU() {
        this(false, (CheckFailStrategy) null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C979010bTU)) {
            return false;
        }
        C979010bTU c979010bTU = (C979010bTU) obj;
        return this.LIZ == c979010bTU.LIZ && this.LIZIZ == c979010bTU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c979010bTU.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RunCheckResult(result=");
        sb.append(this.LIZ);
        sb.append(", failStrategy=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C979010bTU(boolean z, CheckFailStrategy failStrategy, String str) {
        Intrinsics.checkNotNullParameter(failStrategy, "failStrategy");
        this.LIZ = z;
        this.LIZIZ = failStrategy;
        this.LIZJ = str;
    }

    public /* synthetic */ C979010bTU(boolean z, CheckFailStrategy checkFailStrategy, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CheckFailStrategy.DISCARD : checkFailStrategy, (String) null);
    }
}
