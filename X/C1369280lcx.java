package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369280lcx {
    public boolean LIZ;
    public int LIZIZ;
    public String LIZJ;
    public final C1369260lcv LIZLLL;
    public final boolean LJ;
    public int LJFF;

    public C1369280lcx() {
        this(null, false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1369280lcx) {
            return CheckNpe.checkEqual(((C1369280lcx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterContentModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1369280lcx(C1369260lcv c1369260lcv, boolean z, int i) {
        String unzipPath;
        int i2;
        boolean z2 = z;
        C1369260lcv effectInfo = c1369260lcv;
        if ((i & 4) != 0) {
            unzipPath = "";
        } else {
            unzipPath = null;
        }
        effectInfo = (i & 8) != 0 ? new C1369260lcv(0, "", "", "", "", null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null) : effectInfo;
        z2 = (i & 16) != 0 ? false : z2;
        if ((i & 32) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(unzipPath, "unzipPath");
        Intrinsics.checkNotNullParameter(effectInfo, "effectInfo");
        this.LIZ = false;
        this.LIZIZ = 0;
        this.LIZJ = unzipPath;
        this.LIZLLL = effectInfo;
        this.LJ = z2;
        this.LJFF = i2;
    }
}
