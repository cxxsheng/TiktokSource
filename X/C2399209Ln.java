package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2399209Ln {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2399209Ln) {
            return CheckNpe.checkEqual(((C2399209Ln) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterListRequest:%s,%s,%s,%s", LIZ());
    }

    public C2399209Ln(String searchKey, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(searchKey, "searchKey");
        this.LIZ = searchKey;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
