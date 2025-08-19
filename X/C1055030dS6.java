package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dS6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055030dS6 {
    public final String LIZ;
    public final long LIZIZ;
    public long LIZJ = 0;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1055030dS6)) {
            return false;
        }
        C1055030dS6 c1055030dS6 = (C1055030dS6) obj;
        return Intrinsics.areEqual(this.LIZ, c1055030dS6.LIZ) && this.LIZIZ == c1055030dS6.LIZIZ && this.LIZJ == c1055030dS6.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1055030dS6.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeRecorder(eventType=");
        sb.append(this.LIZ);
        sb.append(", startAt=");
        sb.append(this.LIZIZ);
        sb.append(", endAt=");
        sb.append(this.LIZJ);
        sb.append(", commentBravoScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1055030dS6(String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZLLL = str2;
    }
}
