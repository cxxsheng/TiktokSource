package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C813602zr {
    public final String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C813602zr)) {
            return false;
        }
        C813602zr c813602zr = (C813602zr) obj;
        return Intrinsics.areEqual(this.LIZ, c813602zr.LIZ) && this.LIZIZ == c813602zr.LIZIZ && this.LIZJ == c813602zr.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContinuePlayRecord(aid=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", ignoreEnterFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C813602zr(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
