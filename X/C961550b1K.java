package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961550b1K implements InterfaceC961560b1L {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961550b1K) {
            return CheckNpe.checkEqual(((C961550b1K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatOffsetFromWindow:%s", LIZ());
    }

    public C961550b1K(int i) {
        this.LIZ = i;
    }
}
