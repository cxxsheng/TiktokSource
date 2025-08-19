package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TRO {
    public final List<C0TRN> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TRO) {
            return CheckNpe.checkEqual(((C0TRO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadFrameExtractorHelper$MultiMaterialsFrameCheckModel:%s,%s", LIZ());
    }

    public C0TRO(List<C0TRN> packs, int i) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.LIZ = packs;
        this.LIZIZ = i;
    }
}
