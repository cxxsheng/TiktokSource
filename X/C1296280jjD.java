package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296280jjD {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final long LJ;

    public C1296280jjD() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1296280jjD) {
            return CheckNpe.checkEqual(((C1296280jjD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PkgInstallDTO:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1296280jjD(int i) {
        this(Integer.MIN_VALUE, "", 0L, 0L, false);
    }

    public C1296280jjD(int i, String pkgName, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        this.LIZ = pkgName;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = j2;
    }
}
