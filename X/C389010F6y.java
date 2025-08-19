package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0F6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389010F6y {
    public final float LIZ;
    public final InterfaceC386160EyJ<Float> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C389010F6y) {
            return CheckNpe.checkEqual(((C389010F6y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Fade:%s,%s", LIZ());
    }

    public C389010F6y(float f, InterfaceC386160EyJ<Float> interfaceC386160EyJ) {
        this.LIZ = f;
        this.LIZIZ = interfaceC386160EyJ;
    }
}
