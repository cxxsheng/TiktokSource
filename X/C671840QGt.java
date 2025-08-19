package X;

import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671840QGt {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final int LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final String LJIIIZ;
    public final ILiteGiftProtocol LJIIJ;
    public final String LJIIJJI;
    public final C1637900scD LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C671840QGt)) {
            return false;
        }
        C671840QGt c671840QGt = (C671840QGt) obj;
        return Intrinsics.areEqual(this.LIZ, c671840QGt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c671840QGt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c671840QGt.LIZJ) && this.LIZLLL == c671840QGt.LIZLLL && this.LJ == c671840QGt.LJ && this.LJFF == c671840QGt.LJFF && this.LJI == c671840QGt.LJI && Intrinsics.areEqual(this.LJII, c671840QGt.LJII) && this.LJIIIIZZ == c671840QGt.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c671840QGt.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c671840QGt.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c671840QGt.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c671840QGt.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        int i = this.LJ ? 1231 : 1237;
        long j = this.LJFF;
        int i2 = (((((iHashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI) * 31;
        String str2 = this.LJII;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.LJIIIIZZ;
        int i3 = (((i2 + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode4 = (i3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ILiteGiftProtocol iLiteGiftProtocol = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (iLiteGiftProtocol == null ? 0 : iLiteGiftProtocol.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1637900scD c1637900scD = this.LJIIL;
        return iHashCode6 + (c1637900scD != null ? c1637900scD.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        sb.append(this.LIZ);
        sb.append(",type:");
        sb.append(this.LIZLLL);
        sb.append(",isFirst:");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C671840QGt(String animationId, String str, List<String> receiverUids, int i, boolean z, long j, int i2, String str2, long j2, String str3, ILiteGiftProtocol iLiteGiftProtocol, String str4, C1637900scD c1637900scD) {
        Intrinsics.checkNotNullParameter(animationId, "animationId");
        Intrinsics.checkNotNullParameter(receiverUids, "receiverUids");
        this.LIZ = animationId;
        this.LIZIZ = str;
        this.LIZJ = receiverUids;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = j;
        this.LJI = i2;
        this.LJII = str2;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = str3;
        this.LJIIJ = iLiteGiftProtocol;
        this.LJIIJJI = str4;
        this.LJIIL = c1637900scD;
    }
}
