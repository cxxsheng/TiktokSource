package X;

import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21365118cY {
    public final boolean LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final SlideStrategyType LJFF;
    public final float LJI;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), this.LJFF, Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21365118cY) {
            return CheckNpe.checkEqual(((C21365118cY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlideOverInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21365118cY(boolean z, float f, float f2, float f3, float f4, SlideStrategyType strategyType, float f5) {
        Intrinsics.checkNotNullParameter(strategyType, "strategyType");
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = strategyType;
        this.LJI = f5;
    }
}
