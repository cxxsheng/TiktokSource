package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03NH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03NH {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C03NH() {
        boolean z = false;
        this(z, z, (String) null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03NH) {
            return CheckNpe.checkEqual(((C03NH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerStatus:%s,%s,%s,%s", LIZ());
    }

    public C03NH(boolean z, boolean z2, boolean z3, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = tag;
    }

    public /* synthetic */ C03NH(boolean z, boolean z2, String str, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, false, (i & 8) != 0 ? "" : str);
    }
}
