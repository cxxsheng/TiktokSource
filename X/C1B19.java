package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B19, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B19 implements InterfaceC374080Eep {
    public static final C1B19 LJ = new C1B19(false, false, new C1B11(CollectionsKt__CollectionsKt.emptyList(), true), null);
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final C1B11 LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1B19)) {
            return false;
        }
        C1B19 c1b19 = (C1B19) obj;
        return this.LIZ == c1b19.LIZ && this.LIZIZ == c1b19.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1b19.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1b19.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletCinemaUIState(isRefreshing=");
        sb.append(this.LIZ);
        sb.append(", isError=");
        sb.append(this.LIZIZ);
        sb.append(", feedData=");
        sb.append(this.LIZJ);
        sb.append(", skyData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1B19(boolean z, boolean z2, C1B11 feedData, String str) {
        Intrinsics.checkNotNullParameter(feedData, "feedData");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = feedData;
        this.LIZLLL = str;
    }

    public static C1B19 LIZ(C1B19 c1b19, boolean z, boolean z2, C1B11 feedData, String str, int i) {
        if ((i & 1) != 0) {
            z = c1b19.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c1b19.LIZIZ;
        }
        if ((i & 4) != 0) {
            feedData = c1b19.LIZJ;
        }
        if ((i & 8) != 0) {
            str = c1b19.LIZLLL;
        }
        c1b19.getClass();
        Intrinsics.checkNotNullParameter(feedData, "feedData");
        return new C1B19(z, z2, feedData, str);
    }
}
