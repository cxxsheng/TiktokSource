package X;

import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386470m4g {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Integer LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Integer LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1386470m4g)) {
            return false;
        }
        C1386470m4g c1386470m4g = (C1386470m4g) obj;
        return this.LIZ == c1386470m4g.LIZ && this.LIZIZ == c1386470m4g.LIZIZ && this.LIZJ == c1386470m4g.LIZJ && this.LIZLLL == c1386470m4g.LIZLLL && this.LJ == c1386470m4g.LJ && this.LJFF == c1386470m4g.LJFF && this.LJI == c1386470m4g.LJI && this.LJII == c1386470m4g.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1386470m4g.LJIIIIZZ) && this.LJIIIZ == c1386470m4g.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1386470m4g.LJIIJ) && this.LJIIJJI == c1386470m4g.LJIIJJI;
    }

    public final int hashCode() {
        int i = ((((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode = (((i + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Integer num2 = this.LJIIJ;
        return ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "PublishBtnStatus(titleResId=" + this.LIZ + ", iconResId=" + this.LIZIZ + ", isDyLite=" + this.LIZJ + ", showReadPacket=" + this.LIZLLL + ", changeBtnStyle=" + this.LJ + ", needHideIcon=" + this.LJFF + ", visibility=" + this.LJI + ", isJingXuan=" + this.LJII + ", btnBackground=" + this.LJIIIIZZ + ", hasScheduledPublish=" + this.LJIIIZ + ", textColor=" + this.LJIIJ + ", isForcePublishWithoutWatermark=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C1386470m4g(int i, boolean z, boolean z2, boolean z3) {
        this(i, R.drawable.__res_0x7f082751, false, false, z, false, true, false, null, z2, null, z3);
    }

    public C1386470m4g(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Integer num, boolean z7, Integer num2, boolean z8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = z5;
        this.LJII = z6;
        this.LJIIIIZZ = num;
        this.LJIIIZ = z7;
        this.LJIIJ = num2;
        this.LJIIJJI = z8;
    }
}
