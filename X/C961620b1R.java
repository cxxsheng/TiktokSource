package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961620b1R {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ = 0.0f;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961620b1R) {
            return CheckNpe.checkEqual(((C961620b1R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideVideoPlayerConfig:%s,%s,%s", LIZ());
    }

    public C961620b1R(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
