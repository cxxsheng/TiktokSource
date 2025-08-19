package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ovi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639350Ovi {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public long LJFF;

    public C639350Ovi() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C639350Ovi) {
            return CheckNpe.checkEqual(((C639350Ovi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LittleWindowMixerParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C639350Ovi(int i) {
        this(0.0f, 0.0f, 1.0f, 1.0f, 0, 1L);
    }

    public C639350Ovi(float f, float f2, float f3, float f4, int i, long j) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = i;
        this.LJFF = j;
    }
}
