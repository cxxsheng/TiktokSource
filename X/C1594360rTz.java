package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594360rTz {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;

    public C1594360rTz() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1594360rTz) {
            return CheckNpe.checkEqual(((C1594360rTz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublicScreenWaitMessageState:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1594360rTz(int i) {
        this(0, 0, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public C1594360rTz(int i, int i2, float f, float f2, float f3, float f4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
    }
}
