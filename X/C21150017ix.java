package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21150017ix {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final C1647620srt LJI;
    public final InterfaceC1645420soL LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21150017ix)) {
            return false;
        }
        C21150017ix c21150017ix = (C21150017ix) obj;
        return Intrinsics.areEqual(this.LIZ, c21150017ix.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21150017ix.LIZIZ) && this.LIZJ == c21150017ix.LIZJ && this.LIZLLL == c21150017ix.LIZLLL && this.LJ == c21150017ix.LJ && this.LJFF == c21150017ix.LJFF && Intrinsics.areEqual(this.LJI, c21150017ix.LJI) && Intrinsics.areEqual(this.LJII, c21150017ix.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJFF) * 31;
        C1647620srt c1647620srt = this.LJI;
        int iHashCode2 = (i3 + (c1647620srt == null ? 0 : c1647620srt.hashCode())) * 31;
        InterfaceC1645420soL interfaceC1645420soL = this.LJII;
        return iHashCode2 + (interfaceC1645420soL != null ? interfaceC1645420soL.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftRechargeParams(giftRequestId=");
        sb.append(this.LIZ);
        sb.append(", giftSendType=");
        sb.append(this.LIZIZ);
        sb.append(", giftPayMoney=");
        sb.append(this.LIZJ);
        sb.append(", giftPrice=");
        sb.append(this.LIZLLL);
        sb.append(", giftId=");
        sb.append(this.LJ);
        sb.append(", giftCount=");
        sb.append(this.LJFF);
        sb.append(", extraGiftParams=");
        sb.append(this.LJI);
        sb.append(", originGiftParams=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C21150017ix(String str, String str2, long j, long j2, long j3, int i, C1647620srt c1647620srt, int i2) {
        this((i2 & 1) != 0 ? "" : str, str2, j, j2, j3, i, (i2 & 64) != 0 ? new C1647620srt(0) : c1647620srt, (InterfaceC1645420soL) null);
    }

    public C21150017ix(String giftRequestId, String giftSendType, long j, long j2, long j3, int i, C1647620srt c1647620srt, InterfaceC1645420soL interfaceC1645420soL) {
        Intrinsics.checkNotNullParameter(giftRequestId, "giftRequestId");
        Intrinsics.checkNotNullParameter(giftSendType, "giftSendType");
        this.LIZ = giftRequestId;
        this.LIZIZ = giftSendType;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = i;
        this.LJI = c1647620srt;
        this.LJII = interfaceC1645420soL;
    }
}
