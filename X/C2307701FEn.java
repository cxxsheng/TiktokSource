package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307701FEn {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2307701FEn) {
            return CheckNpe.checkEqual(((C2307701FEn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabLottieInfo:%s,%s,%s", LIZ());
    }

    public C2307701FEn(String lottieId, String lottieType, long j) {
        Intrinsics.checkNotNullParameter(lottieId, "lottieId");
        Intrinsics.checkNotNullParameter(lottieType, "lottieType");
        this.LIZ = lottieId;
        this.LIZIZ = lottieType;
        this.LIZJ = j;
    }
}
