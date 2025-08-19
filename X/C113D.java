package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.113D, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C113D {
    public final List<Object> LIZ;
    public final boolean LIZIZ;
    public final Throwable LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C113Q LJFF;

    public C113D() {
        this(0);
    }

    public static C113D LIZ(List data, boolean z, Throwable th, boolean z2, boolean z3, C113Q c113q) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new C113D(data, z, th, z2, z3, c113q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C113D)) {
            return false;
        }
        C113D c113d = (C113D) obj;
        return Intrinsics.areEqual(this.LIZ, c113d.LIZ) && this.LIZIZ == c113d.LIZIZ && Intrinsics.areEqual(this.LIZJ, c113d.LIZJ) && this.LIZLLL == c113d.LIZLLL && this.LJ == c113d.LJ && Intrinsics.areEqual(this.LJFF, c113d.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Throwable th = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (th == null ? 0 : th.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C113Q c113q = this.LJFF;
        return iHashCode2 + (c113q != null ? c113q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListState(data=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(", isLoading=");
        sb.append(this.LIZLLL);
        sb.append(", isRefresh=");
        sb.append(this.LJ);
        sb.append(", friendRelationState=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C113D(int i) {
        this(CollectionsKt__CollectionsKt.emptyList(), true, null, false, true, null);
    }

    public C113D(List<? extends Object> data, boolean z, Throwable th, boolean z2, boolean z3, C113Q c113q) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = z;
        this.LIZJ = th;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = c113q;
    }
}
