package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VCP, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCP {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VCP)) {
            return false;
        }
        C0VCP c0vcp = (C0VCP) obj;
        return Intrinsics.areEqual(this.LIZ, c0vcp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vcp.LIZIZ) && this.LIZJ == c0vcp.LIZJ && this.LIZLLL == c0vcp.LIZLLL && Intrinsics.areEqual(this.LJ, c0vcp.LJ) && this.LJFF == c0vcp.LJFF && this.LJI == c0vcp.LJI && this.LJII == c0vcp.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustLoginShowTrackParam(loginMethodType=");
        sb.append(this.LIZ);
        sb.append(", stage=");
        sb.append(this.LIZIZ);
        sb.append(", isFromSwitchAccount=");
        sb.append(this.LIZJ);
        sb.append(", filterListSize=");
        sb.append(this.LIZLLL);
        sb.append(", lastLoginMethodsSize=");
        sb.append(this.LJ);
        sb.append(", trustedUserSize=");
        sb.append(this.LJFF);
        sb.append(", isCache=");
        sb.append(this.LJI);
        sb.append(", isTimeout=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0VCP(String str, String str2, boolean z, int i, Integer num, int i2, boolean z2, int i3) {
        this(str, str2, z, i, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? false : z2, false);
    }

    public C0VCP(String loginMethodType, String stage, boolean z, int i, Integer num, int i2, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(loginMethodType, "loginMethodType");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = loginMethodType;
        this.LIZIZ = stage;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = num;
        this.LJFF = i2;
        this.LJI = z2;
        this.LJII = z3;
    }
}
