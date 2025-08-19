package X;

import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761410Tn6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final RenderChangeFrom LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C761410Tn6) {
            return CheckNpe.checkEqual(((C761410Tn6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceReplaceEvent:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C761410Tn6(String oldOriginPath, String newOriginPath, RenderChangeFrom changeFrom, String newResourcePath, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(oldOriginPath, "oldOriginPath");
        Intrinsics.checkNotNullParameter(newOriginPath, "newOriginPath");
        Intrinsics.checkNotNullParameter(newResourcePath, "newResourcePath");
        Intrinsics.checkNotNullParameter(changeFrom, "changeFrom");
        this.LIZ = oldOriginPath;
        this.LIZIZ = newOriginPath;
        this.LIZJ = newResourcePath;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = z;
        this.LJI = changeFrom;
    }
}
