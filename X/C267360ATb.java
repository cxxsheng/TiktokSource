package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267360ATb implements InterfaceC1390105Pk {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C267360ATb)) {
            return false;
        }
        C267360ATb c267360ATb = (C267360ATb) obj;
        return Intrinsics.areEqual(this.LIZ, c267360ATb.LIZ) && this.LIZIZ == c267360ATb.LIZIZ && this.LIZJ == c267360ATb.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondPay(appId=");
        sb.append(this.LIZ);
        sb.append(", startId=");
        sb.append(this.LIZIZ);
        sb.append(", diamond=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C267360ATb(String str, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
