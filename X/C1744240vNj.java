package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744240vNj {
    public final String LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1744240vNj) {
            return CheckNpe.checkEqual(((C1744240vNj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatStackRecord:%s,%s,%s,%s", LIZ());
    }

    public C1744240vNj(String cid, int i) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ = cid;
        this.LIZIZ = i;
        this.LIZJ = false;
        this.LIZLLL = false;
    }
}
