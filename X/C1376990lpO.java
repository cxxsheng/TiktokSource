package X;

import android.util.Size;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376990lpO {
    public String LIZ;
    public String LIZIZ;
    public C1376540lof LIZJ;
    public C420430GTu LIZLLL;
    public Size LJ;
    public List<C1376270loE> LJFF;
    public C745600T6l LJI;

    public C1376990lpO() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376990lpO) {
            return CheckNpe.checkEqual(((C1376990lpO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplitResultDagNet$SplitTaskShareData:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1376990lpO(Object obj) {
        C1376540lof c1376540lof = new C1376540lof((Size) null, 3);
        C420430GTu c420430GTu = new C420430GTu(0);
        Size size = new Size(0, 0);
        List<C1376270loE> splitRegions = CollectionsKt__CollectionsKt.emptyList();
        C745600T6l c745600T6l = new C745600T6l();
        Intrinsics.checkNotNullParameter(splitRegions, "splitRegions");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = c1376540lof;
        this.LIZLLL = c420430GTu;
        this.LJ = size;
        this.LJFF = splitRegions;
        this.LJI = c745600T6l;
    }
}
