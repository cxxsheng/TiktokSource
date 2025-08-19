package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11k4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19628111k4 implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19628111k4)) {
            return false;
        }
        C19628111k4 c19628111k4 = (C19628111k4) obj;
        return Intrinsics.areEqual(this.LIZ, c19628111k4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19628111k4.LIZIZ) && this.LIZJ == c19628111k4.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19628111k4.LIZLLL) && this.LJ == c19628111k4.LJ && this.LJFF == c19628111k4.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        return ((((i + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237);
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadClickForPcFCFGIntent(ctx=");
        sb.append(this.LIZ);
        sb.append(", planId=");
        sb.append(this.LIZIZ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZJ);
        sb.append(", openSchema=");
        sb.append(this.LIZLLL);
        sb.append(", reservedStatus=");
        sb.append(this.LJ);
        sb.append(", isQualified=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19628111k4(int i, long j, Context ctx, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = i;
        this.LJFF = z;
    }
}
