package X;

import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Toi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762410Toi {
    public final String LIZ;
    public final RenderChangeFrom LIZIZ;
    public final C762170ToK LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C762410Toi) {
            return CheckNpe.checkEqual(((C762410Toi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RenderConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C762410Toi(String str, RenderChangeFrom renderChangeFrom, C762170ToK c762170ToK, boolean z, int i) {
        this(str, renderChangeFrom, c762170ToK, (i & 8) != 0 ? true : z, false);
    }

    public C762410Toi(String from, RenderChangeFrom buzFrom, C762170ToK size, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(buzFrom, "buzFrom");
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = from;
        this.LIZIZ = buzFrom;
        this.LIZJ = size;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
