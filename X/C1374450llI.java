package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0llI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374450llI {
    public final String LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1374450llI) {
            return CheckNpe.checkEqual(((C1374450llI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiEnhanceQuickSwitchComponent$CacheKey:%s,%s", LIZ());
    }

    public C1374450llI(String originPath, float f) {
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        this.LIZ = originPath;
        this.LIZIZ = f;
    }
}
