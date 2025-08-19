package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005610cAO {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final NearbySyncData LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1005610cAO)) {
            return false;
        }
        C1005610cAO c1005610cAO = (C1005610cAO) obj;
        return Intrinsics.areEqual(this.LIZ, c1005610cAO.LIZ) && this.LIZIZ == c1005610cAO.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1005610cAO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1005610cAO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1005610cAO.LJ) && Intrinsics.areEqual(this.LJFF, c1005610cAO.LJFF) && Intrinsics.areEqual(this.LJI, c1005610cAO.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        NearbySyncData nearbySyncData = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (nearbySyncData == null ? 0 : nearbySyncData.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJI;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfflineCardMobData(eventName=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", msg=");
        sb.append(this.LIZJ);
        sb.append(", syncData=");
        sb.append(this.LIZLLL);
        sb.append(", cacheSource=");
        sb.append(this.LJ);
        sb.append(", poiId=");
        sb.append(this.LJFF);
        sb.append(", geckoReady=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1005610cAO(String eventName, int i, String str, NearbySyncData nearbySyncData, Integer num, String str2, Boolean bool, int i2) {
        nearbySyncData = (i2 & 8) != 0 ? null : nearbySyncData;
        num = (i2 & 16) != 0 ? null : num;
        str2 = (i2 & 32) != 0 ? null : str2;
        bool = (i2 & 64) != 0 ? null : bool;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = nearbySyncData;
        this.LJ = num;
        this.LJFF = str2;
        this.LJI = bool;
    }
}
