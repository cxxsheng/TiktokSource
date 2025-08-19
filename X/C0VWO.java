package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWO {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VWO)) {
            return false;
        }
        C0VWO c0vwo = (C0VWO) obj;
        return Intrinsics.areEqual(this.LIZ, c0vwo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vwo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vwo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vwo.LIZLLL) && this.LJ == c0vwo.LJ && this.LJFF == c0vwo.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountStrategyParam(loginMethod=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(", updateNoOperation=");
        sb.append(this.LJ);
        sb.append(", shouldUpdateData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VWO(String loginMethod, String scene, String str, String str2, boolean z, int i) {
        boolean z2;
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        if ((i & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 32) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = loginMethod;
        this.LIZIZ = scene;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = z2;
        this.LJFF = z;
    }
}
