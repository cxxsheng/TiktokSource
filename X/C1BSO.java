package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BSO {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public C1BSO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BSO)) {
            return false;
        }
        C1BSO c1bso = (C1BSO) obj;
        return Intrinsics.areEqual(this.LIZ, c1bso.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bso.LIZIZ) && this.LIZJ == c1bso.LIZJ && this.LIZLLL == c1bso.LIZLLL && this.LJ == c1bso.LJ && Intrinsics.areEqual(this.LJFF, c1bso.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandingInfo(landingTab=");
        sb.append(this.LIZ);
        sb.append(", publishTab=");
        sb.append(this.LIZIZ);
        sb.append(", showLoadingOnPublishAndLandingTab=");
        sb.append(this.LIZJ);
        sb.append(", needShowLoading=");
        sb.append(this.LIZLLL);
        sb.append(", needChangeTab=");
        sb.append(this.LJ);
        sb.append(", insertTab=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1BSO(int i) {
        this(false, "homepage_hot_container", "homepage_hot_container", "unknown", true, true);
    }

    public static boolean LIZ(String str, String str2) {
        if ((Intrinsics.areEqual(str, "homepage_hot_container") || Intrinsics.areEqual(str, "homepage_hot")) && (Intrinsics.areEqual(str2, "homepage_hot_container") || Intrinsics.areEqual(str2, "homepage_hot"))) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public C1BSO(boolean z, String landingTab, String str, String insertTab, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(landingTab, "landingTab");
        Intrinsics.checkNotNullParameter(insertTab, "insertTab");
        this.LIZ = landingTab;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = insertTab;
    }
}
