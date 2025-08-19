package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708270uRi {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1708270uRi)) {
            return false;
        }
        C1708270uRi c1708270uRi = (C1708270uRi) obj;
        return Intrinsics.areEqual(this.LIZ, c1708270uRi.LIZ) && this.LIZIZ == c1708270uRi.LIZIZ && this.LIZJ == c1708270uRi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1708270uRi.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LIZLLL;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgInfo(uuid=");
        sb.append(this.LIZ);
        sb.append(", msgId=");
        sb.append(this.LIZIZ);
        sb.append(", orderIndex=");
        sb.append(this.LIZJ);
        sb.append(", descForDebug=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1708270uRi(String uuid, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = uuid;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
    }
}
