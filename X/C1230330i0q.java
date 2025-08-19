package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230330i0q implements InterfaceC534800KrT {
    public final C1BBI LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1230330i0q) {
            return CheckNpe.checkEqual(((C1230330i0q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobFmpAction:%s,%s,%s,%s", LIZ());
    }

    public C1230330i0q(C1BBI cardMobInfo, boolean z, boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        this.LIZ = cardMobInfo;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = jCurrentTimeMillis;
    }
}
