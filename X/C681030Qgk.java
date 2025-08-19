package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681030Qgk {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final float LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C681030Qgk) {
            return CheckNpe.checkEqual(((C681030Qgk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IndicatorConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public C681030Qgk(String enableText, String disableText, long j, float f, int i) {
        f = (i & 8) != 0 ? 32.0f : f;
        Intrinsics.checkNotNullParameter(enableText, "enableText");
        Intrinsics.checkNotNullParameter(disableText, "disableText");
        this.LIZ = enableText;
        this.LIZIZ = disableText;
        this.LIZJ = j;
        this.LIZLLL = f;
        this.LJ = 0;
    }
}
