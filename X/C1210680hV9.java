package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hV9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210680hV9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1210680hV9) {
            return CheckNpe.checkEqual(((C1210680hV9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DepthRecordModel:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1210680hV9(String enterFrom, String searchSource, String tabType, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = enterFrom;
        this.LIZIZ = searchSource;
        this.LIZJ = tabType;
        this.LIZLLL = i;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = i2;
        this.LJII = i3;
    }
}
