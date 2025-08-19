package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816720xGd {
    public final String LIZ;
    public final Long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C1816720xGd() {
        this(null, 0 == true ? 1 : 0, 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1816720xGd)) {
            return false;
        }
        C1816720xGd c1816720xGd = (C1816720xGd) obj;
        return Intrinsics.areEqual(this.LIZ, c1816720xGd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1816720xGd.LIZIZ) && this.LIZJ == c1816720xGd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1816720xGd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1816720xGd.LJ) && Intrinsics.areEqual(this.LJFF, c1816720xGd.LJFF) && Intrinsics.areEqual(this.LJI, c1816720xGd.LJI) && Intrinsics.areEqual(this.LJII, c1816720xGd.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiRequestInfo(api=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", role=");
        sb.append(this.LIZLLL);
        sb.append(", mediaType=");
        sb.append(this.LJ);
        sb.append(", chatType=");
        sb.append(this.LJFF);
        sb.append(", source=");
        sb.append(this.LJI);
        sb.append(", enterFrom=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1816720xGd(String str, Long l, long j, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }

    public /* synthetic */ C1816720xGd(String str, Long l, long j, String str2, String str3, String str4, String str5, String str6, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) == 0 ? str6 : null);
    }
}
