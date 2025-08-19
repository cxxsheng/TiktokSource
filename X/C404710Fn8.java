package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404710Fn8 {
    public final boolean LIZ;
    public final long LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404710Fn8)) {
            return false;
        }
        C404710Fn8 c404710Fn8 = (C404710Fn8) obj;
        return this.LIZ == c404710Fn8.LIZ && this.LIZIZ == c404710Fn8.LIZIZ && Intrinsics.areEqual(this.LIZJ, c404710Fn8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404710Fn8.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LIZJ;
        int iHashCode = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherApiStepData(successful=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404710Fn8(long j, String str, Long l, boolean z) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = l;
        this.LIZLLL = str;
    }
}
