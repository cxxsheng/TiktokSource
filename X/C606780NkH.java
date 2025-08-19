package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606780NkH {
    public static final /* synthetic */ int LJFF = 0;
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C606780NkH) {
            return CheckNpe.checkEqual(((C606780NkH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowProductSortBarVO$Sorter:%s,%s,%s,%s,%s", LIZ());
    }

    public C606780NkH(long j, String title, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = j;
        this.LIZIZ = title;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
