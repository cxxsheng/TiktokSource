package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785810UlM {
    public final String LIZ;
    public final double LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785810UlM) {
            return CheckNpe.checkEqual(((C785810UlM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PredictionData:%s,%s", LIZ());
    }

    public C785810UlM(String sceneId, double d) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.LIZ = sceneId;
        this.LIZIZ = d;
    }
}
