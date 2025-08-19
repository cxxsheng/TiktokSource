package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790010wZY implements InterfaceC348701Gw {
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790010wZY)) {
            return false;
        }
        C1790010wZY c1790010wZY = (C1790010wZY) obj;
        return Intrinsics.areEqual(this.LIZ, c1790010wZY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1790010wZY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1790010wZY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1790010wZY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1790010wZY.LJ) && this.LJFF == c1790010wZY.LJFF && this.LJI == c1790010wZY.LJI && this.LJII == c1790010wZY.LJII;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (((((((((l == null ? 0 : l.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJII;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzJournalEntity(id=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", componentType=");
        sb.append(this.LIZJ);
        sb.append(", uid=");
        sb.append(this.LIZLLL);
        sb.append(", domain=");
        sb.append(this.LJ);
        sb.append(", timeOfShow=");
        sb.append(this.LJFF);
        sb.append(", timeOfHide=");
        sb.append(this.LJI);
        sb.append(", timeOfConsume=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1790010wZY(Long l, String str, String str2, String str3, String str4, long j, int i) {
        this((i & 1) != 0 ? null : l, str, str2, str3, str4, (i & 32) != 0 ? 0L : j, 0L, 0L);
    }

    public C1790010wZY(Long l, String componentId, String componentType, String uid, String domain, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ = l;
        this.LIZIZ = componentId;
        this.LIZJ = componentType;
        this.LIZLLL = uid;
        this.LJ = domain;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = j3;
    }
}
