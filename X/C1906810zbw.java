package X;

import android.graphics.Rect;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906810zbw {
    public final String LIZ;
    public final DiffType LIZIZ;
    public final Rect LIZJ;
    public final Rect LIZLLL;
    public final C1906820zbx LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1906810zbw) {
            return CheckNpe.checkEqual(((C1906810zbw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiffResultItem:%s,%s,%s,%s,%s", LIZ());
    }

    public C1906810zbw(String viewIdentifyId, DiffType diffType, Rect rect, Rect rect2, C1906820zbx c1906820zbx) {
        Intrinsics.checkNotNullParameter(viewIdentifyId, "viewIdentifyId");
        Intrinsics.checkNotNullParameter(diffType, "diffType");
        this.LIZ = viewIdentifyId;
        this.LIZIZ = diffType;
        this.LIZJ = rect;
        this.LIZLLL = rect2;
        this.LJ = c1906820zbx;
    }
}
