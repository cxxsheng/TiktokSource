package X;

import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverSelectorUpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766150Tuk {
    public final String LIZ;
    public final CoverSelectorUpdateType LIZIZ;
    public final CoverSelectorUpdateType LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C766150Tuk) {
            return CheckNpe.checkEqual(((C766150Tuk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverUpdateAction:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C766150Tuk(String action, CoverSelectorUpdateType fromOperationType, CoverSelectorUpdateType toOperationType, float f, float f2, String fromFilePath, String toFilePath) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(fromOperationType, "fromOperationType");
        Intrinsics.checkNotNullParameter(toOperationType, "toOperationType");
        Intrinsics.checkNotNullParameter(fromFilePath, "fromFilePath");
        Intrinsics.checkNotNullParameter(toFilePath, "toFilePath");
        this.LIZ = action;
        this.LIZIZ = fromOperationType;
        this.LIZJ = toOperationType;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = fromFilePath;
        this.LJI = toFilePath;
    }
}
