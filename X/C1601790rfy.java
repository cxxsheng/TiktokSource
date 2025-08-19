package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601790rfy implements InterfaceC775090ULw {
    public float a;
    public float b;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.a), Float.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1601790rfy) {
            return CheckNpe.checkEqual(((C1601790rfy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Size:%s,%s", LIZ());
    }

    public C1601790rfy(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
