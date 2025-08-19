package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20693215rT {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF = "0";
    public final String LJI = "notes";
    public final String LJII = "shoot";
    public final int LJIIIIZZ = 122;
    public final int LJIIIZ = 1;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20693215rT)) {
            return false;
        }
        C20693215rT c20693215rT = (C20693215rT) obj;
        return Intrinsics.areEqual(this.LIZ, c20693215rT.LIZ) && this.LIZIZ == c20693215rT.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20693215rT.LIZJ) && this.LIZLLL == c20693215rT.LIZLLL && this.LJ == c20693215rT.LJ && Intrinsics.areEqual(this.LJFF, c20693215rT.LJFF) && Intrinsics.areEqual(this.LJI, c20693215rT.LJI) && Intrinsics.areEqual(this.LJII, c20693215rT.LJII) && this.LJIIIIZZ == c20693215rT.LJIIIIZZ && this.LJIIIZ == c20693215rT.LJIIIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        return ((((((((((((((i + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentReadParams(aid=");
        sb.append(this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(", followStatus=");
        sb.append(this.LIZLLL);
        sb.append(", followerStatus=");
        sb.append(this.LJ);
        sb.append(", isShowMask=");
        sb.append(this.LJFF);
        sb.append(", momentType=");
        sb.append(this.LJI);
        sb.append(", contentSource=");
        sb.append(this.LJII);
        sb.append(", awemeType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", playDelta=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20693215rT(String str, long j, String str2, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
