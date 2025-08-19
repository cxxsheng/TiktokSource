package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03X6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03X6 {
    public int LIZ = 0;
    public float LIZIZ = 0.0f;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03X6) {
            return CheckNpe.checkEqual(((C03X6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrameLabelBuildHelper$FrameDataBuffer:%s,%s,%s", LIZ());
    }

    public C03X6(int i) {
        this.LIZJ = i;
    }
}
