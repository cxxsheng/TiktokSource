package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C842803Ax {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C842803Ax) {
            return CheckNpe.checkEqual(((C842803Ax) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentCounter:%s,%s,%s,%s,%s", LIZ());
    }

    public C842803Ax() {
        this(0, -1L, 0, "", false);
    }

    public C842803Ax(int i, long j, int i2, String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = z;
    }
}
