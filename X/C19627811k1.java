package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11k1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19627811k1 implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19627811k1)) {
            return false;
        }
        C19627811k1 c19627811k1 = (C19627811k1) obj;
        return Intrinsics.areEqual(this.LIZ, c19627811k1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19627811k1.LIZIZ) && this.LIZJ == c19627811k1.LIZJ && this.LIZLLL == c19627811k1.LIZLLL && Intrinsics.areEqual(this.LJ, c19627811k1.LJ) && this.LJFF == c19627811k1.LJFF && this.LJI == c19627811k1.LJI && this.LJII == c19627811k1.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c19627811k1.LJIIIIZZ) && this.LJIIIZ == c19627811k1.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (((((((i + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31;
        String str3 = this.LJIIIIZZ;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIIIZ;
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadClickForFCFGIntent(ctx=");
        sb.append(this.LIZ);
        sb.append(", planId=");
        sb.append(this.LIZIZ);
        sb.append(", testPlanOpenType=");
        sb.append(this.LIZJ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZLLL);
        sb.append(", reserveSuccessOpenSchema=");
        sb.append(this.LJ);
        sb.append(", reservedStatus=");
        sb.append(this.LJFF);
        sb.append(", isQualified=");
        sb.append(this.LJI);
        sb.append(", testQualificationType=");
        sb.append(this.LJII);
        sb.append(", activationCode=");
        sb.append(this.LJIIIIZZ);
        sb.append(", gameStage=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19627811k1(Context ctx, String str, int i, long j, String str2, int i2, boolean z, int i3, String str3, int i4) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = i3;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = i4;
    }
}
