package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11k0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19627711k0 implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19627711k0)) {
            return false;
        }
        C19627711k0 c19627711k0 = (C19627711k0) obj;
        return Intrinsics.areEqual(this.LIZ, c19627711k0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19627711k0.LIZIZ) && this.LIZJ == c19627711k0.LIZJ && this.LIZLLL == c19627711k0.LIZLLL && Intrinsics.areEqual(this.LJ, c19627711k0.LJ) && this.LJFF == c19627711k0.LJFF && this.LJI == c19627711k0.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LJ;
        return ((((i + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI;
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadClickForOpenIntent(ctx=");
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
        sb.append(", gameStage=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19627711k0(Context ctx, String str, int i, long j, String str2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = str2;
        this.LJFF = i2;
        this.LJI = i3;
    }
}
