package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766180Tun {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final List<Integer> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C766180Tun) {
            return CheckNpe.checkEqual(((C766180Tun) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendCoverLayoutResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C766180Tun(String imageUrl, float f, float f2, float f3, List<Integer> overlappedIndices) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(overlappedIndices, "overlappedIndices");
        this.LIZ = imageUrl;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = overlappedIndices;
    }
}
