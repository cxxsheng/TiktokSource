package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575190qz4 {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final boolean LJ;

    public C1575190qz4() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1575190qz4) {
            return CheckNpe.checkEqual(((C1575190qz4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1575190qz4(int i) {
        this(2, 600000L, true, true, true);
    }

    public C1575190qz4(int i, long j, boolean z, boolean z2, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = j;
        this.LJ = z3;
    }
}
