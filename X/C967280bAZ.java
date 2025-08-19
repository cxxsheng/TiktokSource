package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967280bAZ {
    public final String LIZ;
    public final long LIZIZ;
    public final C958800awt LIZJ;
    public final C958800awt LIZLLL;
    public final Map<String, String> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C967280bAZ) {
            return CheckNpe.checkEqual(((C967280bAZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardFmpData:%s,%s,%s,%s,%s", LIZ());
    }

    public C967280bAZ(String tag, long j, C958800awt sizeStable, C958800awt posStable, Map<String, String> extraData) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(sizeStable, "sizeStable");
        Intrinsics.checkNotNullParameter(posStable, "posStable");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        this.LIZ = tag;
        this.LIZIZ = j;
        this.LIZJ = sizeStable;
        this.LIZLLL = posStable;
        this.LJ = extraData;
    }
}
