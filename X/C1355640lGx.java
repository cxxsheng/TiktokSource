package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355640lGx {
    public final AbstractC1354770lFY LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1355640lGx) {
            return CheckNpe.checkEqual(((C1355640lGx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IInfoStickerMainPager$Page:%s,%s,%s", LIZ());
    }

    public C1355640lGx(AbstractC1354770lFY abstractC1354770lFY) {
        String name = abstractC1354770lFY.LIZIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = abstractC1354770lFY;
        this.LIZIZ = name;
        this.LIZJ = name;
    }
}
