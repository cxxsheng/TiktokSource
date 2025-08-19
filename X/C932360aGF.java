package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932360aGF {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C932360aGF)) {
            return false;
        }
        C932360aGF c932360aGF = (C932360aGF) obj;
        return this.LIZ == c932360aGF.LIZ && this.LIZIZ == c932360aGF.LIZIZ && Intrinsics.areEqual(this.LIZJ, c932360aGF.LIZJ) && this.LIZLLL == c932360aGF.LIZLLL && Intrinsics.areEqual(this.LJ, c932360aGF.LJ) && this.LJFF == c932360aGF.LJFF && Intrinsics.areEqual(this.LJI, c932360aGF.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        long j2 = this.LIZLLL;
        int i = (iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j3 = this.LJFF;
        int i2 = (((i + iHashCode2) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str2 = this.LJI;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoreEntranceRequestParams(tabLiveEntranceRoomId=");
        sb.append(this.LIZ);
        sb.append(", entranceType=");
        sb.append(this.LIZIZ);
        sb.append(", tabLiveEntranceAnchorId=");
        sb.append(this.LIZJ);
        sb.append(", shortTopicId=");
        sb.append(this.LIZLLL);
        sb.append(", shortTopicContent=");
        sb.append(this.LJ);
        sb.append(", topicId=");
        sb.append(this.LJFF);
        sb.append(", topicContent=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C932360aGF() {
        this(0L, -1L, "", -1, -1L, "", "");
    }

    public C932360aGF(long j, long j2, String tabLiveEntranceAnchorId, int i, long j3, String str, String str2) {
        Intrinsics.checkNotNullParameter(tabLiveEntranceAnchorId, "tabLiveEntranceAnchorId");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = tabLiveEntranceAnchorId;
        this.LIZLLL = j2;
        this.LJ = str;
        this.LJFF = j3;
        this.LJI = str2;
    }
}
