package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962580b2z {
    public final boolean LIZ;
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962580b2z) {
            return CheckNpe.checkEqual(((C962580b2z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkylightViewModel$SkylightHeightChangeEvent:%s,%s", LIZ());
    }

    public C962580b2z(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
