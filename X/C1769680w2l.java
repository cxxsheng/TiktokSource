package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0w2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769680w2l {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1769680w2l) {
            return CheckNpe.checkEqual(((C1769680w2l) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NowCameraZoomConfig:%s,%s,%s", LIZ());
    }

    public C1769680w2l() {
        this(1.0f, 1.0f, 1.0f);
    }

    public C1769680w2l(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
