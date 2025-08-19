package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0SGM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGM {
    public final float LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SGM) {
            return CheckNpe.checkEqual(((C0SGM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelVolumeInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0SGM(float f, boolean z, int i) {
        this(f, (i & 2) != 0 ? false : z, false);
    }

    public C0SGM(float f, boolean z, boolean z2) {
        this.LIZ = f;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
