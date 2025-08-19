package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520830pZO {
    public HashSet<String> LIZ;
    public HashSet<String> LIZIZ;
    public HashSet<String> LIZJ;
    public final HashSet<String> LIZLLL;
    public final HashSet<String> LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1520830pZO() {
        HashSet hashSet = null;
        this(hashSet, hashSet, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1520830pZO)) {
            return false;
        }
        C1520830pZO c1520830pZO = (C1520830pZO) obj;
        return Intrinsics.areEqual(this.LIZ, c1520830pZO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1520830pZO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1520830pZO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1520830pZO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1520830pZO.LJ);
    }

    public final int hashCode() {
        HashSet<String> hashSet = this.LIZ;
        int iHashCode = (hashSet == null ? 0 : hashSet.hashCode()) * 31;
        HashSet<String> hashSet2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (hashSet2 == null ? 0 : hashSet2.hashCode())) * 31;
        HashSet<String> hashSet3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (hashSet3 == null ? 0 : hashSet3.hashCode())) * 31;
        HashSet<String> hashSet4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (hashSet4 == null ? 0 : hashSet4.hashCode())) * 31;
        HashSet<String> hashSet5 = this.LJ;
        return iHashCode4 + (hashSet5 != null ? hashSet5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadOptConfig(threadOptSchemas=");
        sb.append(this.LIZ);
        sb.append(", syncMethods=");
        sb.append(this.LIZIZ);
        sb.append(", asyncMethods=");
        sb.append(this.LIZJ);
        sb.append(", mainThreadMethods=");
        sb.append(this.LIZLLL);
        sb.append(", mainThreadOptMethods=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1520830pZO(HashSet hashSet, HashSet hashSet2, int i) {
        this((i & 1) != 0 ? null : hashSet, null, (i & 4) != 0 ? null : hashSet2, null, null);
    }

    public C1520830pZO(HashSet<String> hashSet, HashSet<String> hashSet2, HashSet<String> hashSet3, HashSet<String> hashSet4, HashSet<String> hashSet5) {
        this.LIZ = hashSet;
        this.LIZIZ = hashSet2;
        this.LIZJ = hashSet3;
        this.LIZLLL = hashSet4;
        this.LJ = hashSet5;
    }
}
