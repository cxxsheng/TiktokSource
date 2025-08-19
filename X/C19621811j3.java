package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11j3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19621811j3 implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19621811j3)) {
            return false;
        }
        C19621811j3 c19621811j3 = (C19621811j3) obj;
        return Intrinsics.areEqual(this.LIZ, c19621811j3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19621811j3.LIZIZ) && this.LIZJ == c19621811j3.LIZJ && this.LIZLLL == c19621811j3.LIZLLL && this.LJ == c19621811j3.LJ && Intrinsics.areEqual(this.LJFF, c19621811j3.LJFF) && Intrinsics.areEqual(this.LJI, c19621811j3.LJI) && Intrinsics.areEqual(this.LJII, c19621811j3.LJII) && this.LJIIIIZZ == c19621811j3.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c19621811j3.LJIIIZ) && this.LJIIJ == c19621811j3.LJIIJ && this.LJIIJJI == c19621811j3.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        String str5 = this.LJIIIZ;
        return ((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        return "NewBetaSignUpClickIntent(ctx=" + this.LIZ + ", applyUrl=" + this.LIZIZ + ", supportPlatform=" + this.LIZJ + ", isSupportAndroid=" + this.LIZLLL + ", isApplied=" + this.LJ + ", planId=" + this.LJFF + ", successToastForNative=" + this.LJI + ", signResultForLynx=" + this.LJII + ", reservedStatus=" + this.LJIIIIZZ + ", applySuccessSchema=" + this.LJIIIZ + ", gameStage=" + this.LJIIJ + ", isPC=" + this.LJIIJJI + ')';
    }

    public C19621811j3(Context ctx, String str, long j, boolean z, boolean z2, String str2, String str3, String str4, int i, String str5, int i2, boolean z3) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = i;
        this.LJIIIZ = str5;
        this.LJIIJ = i2;
        this.LJIIJJI = z3;
    }
}
