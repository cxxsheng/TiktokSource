package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961890b1s {
    public final boolean LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961890b1s)) {
            return false;
        }
        C961890b1s c961890b1s = (C961890b1s) obj;
        return this.LIZ == c961890b1s.LIZ && this.LIZIZ == c961890b1s.LIZIZ && Intrinsics.areEqual(this.LIZJ, c961890b1s.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZJ;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(guidePageShow=");
        sb.append(this.LIZ);
        sb.append(", guidePageDuration=");
        sb.append(this.LIZIZ);
        sb.append(", guidePageText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961890b1s(boolean z, long j, String str) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
