package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601840rg3 implements InterfaceC775090ULw {
    public float a = 0.0f;
    public float b = 0.0f;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.a), Float.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1601840rg3) {
            return CheckNpe.checkEqual(((C1601840rg3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Position:%s,%s", LIZ());
    }
}
