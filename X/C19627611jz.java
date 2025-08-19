package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19627611jz implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19627611jz)) {
            return false;
        }
        C19627611jz c19627611jz = (C19627611jz) obj;
        return Intrinsics.areEqual(this.LIZ, c19627611jz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19627611jz.LIZIZ) && this.LIZJ == c19627611jz.LIZJ && this.LIZLLL == c19627611jz.LIZLLL && Intrinsics.areEqual(this.LJ, c19627611jz.LJ) && this.LJFF == c19627611jz.LJFF && Intrinsics.areEqual(this.LJI, c19627611jz.LJI) && this.LJII == c19627611jz.LJII && this.LJIIIIZZ == c19627611jz.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (((i + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31;
        String str3 = this.LJI;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadClickForQuestionnaireIntent(ctx=");
        sb.append(this.LIZ);
        sb.append(", planId=");
        sb.append(this.LIZIZ);
        sb.append(", testPlanOpenType=");
        sb.append(this.LIZJ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZLLL);
        sb.append(", reserveSuccessOpenSchema=");
        sb.append(this.LJ);
        sb.append(", testQualificationType=");
        sb.append(this.LJFF);
        sb.append(", activationCode=");
        sb.append(this.LJI);
        sb.append(", reservedStatus=");
        sb.append(this.LJII);
        sb.append(", gameStage=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19627611jz(Context ctx, String str, int i, long j, String str2, int i2, String str3, int i3, int i4) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = i2;
        this.LJI = str3;
        this.LJII = i3;
        this.LJIIIIZZ = i4;
    }
}
