package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ttreader.tthtmlparser.dyreader.TTEpubPageData;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.1Bry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222511Bry {
    public final String LIZ;
    public final IntRange LIZIZ;
    public final List<C2222921Bsd> LIZJ;
    public final TTEpubPageData LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final float LJI;
    public final float LJII;
    public final float LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2222511Bry) {
            return CheckNpe.checkEqual(((C2222511Bry) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComposedPage:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        if (this.LJ == this.LJFF - 1) {
            return true;
        }
        return false;
    }

    public C2222511Bry(String raw, IntRange range, List<C2222921Bsd> attachments, TTEpubPageData ttPage, int i, int i2, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(ttPage, "ttPage");
        this.LIZ = raw;
        this.LIZIZ = range;
        this.LIZJ = attachments;
        this.LIZLLL = ttPage;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = f;
        this.LJII = f2;
        this.LJIIIIZZ = f3;
    }
}
