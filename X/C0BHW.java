package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHW, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BHW {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0BHW) {
            return CheckNpe.checkEqual(((C0BHW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DebugLocalResourceListAdapter$AssetDebugModel:%s,%s,%s,%s", LIZ());
    }

    public C0BHW(long j, String assetCleanType, String assetSize, String md5) {
        Intrinsics.checkNotNullParameter(assetCleanType, "assetCleanType");
        Intrinsics.checkNotNullParameter(assetSize, "assetSize");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LIZ = j;
        this.LIZIZ = assetCleanType;
        this.LIZJ = assetSize;
        this.LIZLLL = md5;
    }
}
