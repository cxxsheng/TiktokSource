package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x8D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811500x8D {
    public final Long LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final Long LJFF;
    public final boolean LJI;
    public final String LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1811500x8D() {
        boolean z = false;
        this((Long) null, (String) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), z, (Long) (0 == true ? 1 : 0), z, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1811500x8D)) {
            return false;
        }
        C1811500x8D c1811500x8D = (C1811500x8D) obj;
        return Intrinsics.areEqual(this.LIZ, c1811500x8D.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1811500x8D.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1811500x8D.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1811500x8D.LIZLLL) && this.LJ == c1811500x8D.LJ && Intrinsics.areEqual(this.LJFF, c1811500x8D.LJFF) && this.LJI == c1811500x8D.LJI && Intrinsics.areEqual(this.LJII, c1811500x8D.LJII);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Long l2 = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupRtcEnterData(callId=");
        sb.append(this.LIZ);
        sb.append(", rtcConversationId=");
        sb.append(this.LIZIZ);
        sb.append(", onlineDot=");
        sb.append(this.LIZJ);
        sb.append(", onlineStatus=");
        sb.append(this.LIZLLL);
        sb.append(", fromDebugPage=");
        sb.append(this.LJ);
        sb.append(", startCallMillis=");
        sb.append(this.LJFF);
        sb.append(", isAutoAccept=");
        sb.append(this.LJI);
        sb.append(", tokenID=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1811500x8D(Long l, String str, Integer num, String str2, boolean z, Long l2, boolean z2, String str3) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = z;
        this.LJFF = l2;
        this.LJI = z2;
        this.LJII = str3;
    }

    public /* synthetic */ C1811500x8D(Long l, String str, Integer num, String str2, boolean z, Long l2, boolean z2, int i) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : l2, (i & 64) != 0 ? false : z2, (String) null);
    }
}
