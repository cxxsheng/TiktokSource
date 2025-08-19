package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194784112l {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C194784112l) {
            return CheckNpe.checkEqual(((C194784112l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchUserRequestParam:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C194784112l(String keyword, long j) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = j;
        this.LIZIZ = keyword;
        this.LIZJ = 10;
        this.LIZLLL = 1;
        this.LJ = 1;
        this.LJFF = 0;
        this.LJI = "find_friends";
    }
}
