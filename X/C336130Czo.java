package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Czo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336130Czo {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF;

    public C336130Czo() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C336130Czo)) {
            return false;
        }
        C336130Czo c336130Czo = (C336130Czo) obj;
        return Intrinsics.areEqual(this.LIZ, c336130Czo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c336130Czo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c336130Czo.LIZJ) && this.LIZLLL == c336130Czo.LIZLLL && this.LJ == c336130Czo.LJ && Intrinsics.areEqual(this.LJFF, c336130Czo.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str4 = this.LJFF;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DepositPreSaleAppointmentMeta(liveRoomId=");
        sb.append(this.LIZ);
        sb.append(", authorId=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", fromLive=");
        sb.append(this.LIZLLL);
        sb.append(", fromVideo=");
        sb.append(this.LJ);
        sb.append(", promotionId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C336130Czo(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = null;
    }
}
