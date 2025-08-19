package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUT {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GUT)) {
            return false;
        }
        C0GUT c0gut = (C0GUT) obj;
        return this.LIZ == c0gut.LIZ && this.LIZIZ == c0gut.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0gut.LIZJ) && this.LIZLLL == c0gut.LIZLLL && Intrinsics.areEqual(this.LJ, c0gut.LJ) && Intrinsics.areEqual(this.LJFF, c0gut.LJFF) && Intrinsics.areEqual(this.LJI, c0gut.LJI) && this.LJII == c0gut.LJII;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJI.hashCode()) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketSendRequest(redPacketTotalAmount=");
        sb.append(this.LIZ);
        sb.append(", redPacketCount=");
        sb.append(this.LIZIZ);
        sb.append(", redPacketOrderId=");
        sb.append(this.LIZJ);
        sb.append(", permission=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", lastRedPacketId=");
        sb.append(this.LJFF);
        sb.append(", attach=");
        sb.append(this.LJI);
        sb.append(", videoPermission=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GUT(int i, String redPacketOrderId, String attach) {
        Intrinsics.checkNotNullParameter(redPacketOrderId, "redPacketOrderId");
        Intrinsics.checkNotNullParameter(attach, "attach");
        this.LIZ = 0L;
        this.LIZIZ = i;
        this.LIZJ = redPacketOrderId;
        this.LIZLLL = 0;
        this.LJ = "";
        this.LJFF = null;
        this.LJI = attach;
        this.LJII = 0;
    }
}
