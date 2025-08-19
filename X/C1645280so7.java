package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0so7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645280so7 {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;
    public final Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1645280so7)) {
            return false;
        }
        C1645280so7 c1645280so7 = (C1645280so7) obj;
        return this.LIZ == c1645280so7.LIZ && this.LIZIZ == c1645280so7.LIZIZ && this.LIZJ == c1645280so7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1645280so7.LIZLLL) && Intrinsics.areEqual(this.LJ, c1645280so7.LJ) && Intrinsics.areEqual(this.LJFF, c1645280so7.LJFF) && this.LJI == c1645280so7.LJI && Intrinsics.areEqual(this.LJII, c1645280so7.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1645280so7.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatGiftInfo(giftId=");
        sb.append(this.LIZ);
        sb.append(", diamond=");
        sb.append(this.LIZIZ);
        sb.append(", sendCount=");
        sb.append(this.LIZJ);
        sb.append(", toUserId=");
        sb.append(this.LIZLLL);
        sb.append(", requestPage=");
        sb.append(this.LJ);
        sb.append(", giftSourceLog=");
        sb.append(this.LJFF);
        sb.append(", buffLevel=");
        sb.append(this.LJI);
        sb.append(", giftShowFrom=");
        sb.append(this.LJII);
        sb.append(", sendGiftLog=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1645280so7(long j, int i, int i2, String toUserId, String requestPage, String giftSourceLog, int i3, String giftShowFrom, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(giftSourceLog, "giftSourceLog");
        Intrinsics.checkNotNullParameter(giftShowFrom, "giftShowFrom");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = toUserId;
        this.LJ = requestPage;
        this.LJFF = giftSourceLog;
        this.LJI = i3;
        this.LJII = giftShowFrom;
        this.LJIIIIZZ = map;
    }
}
