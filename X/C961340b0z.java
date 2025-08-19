package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961340b0z implements InterfaceC961310b0w {
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961340b0z) {
            return CheckNpe.checkEqual(((C961340b0z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RelatedVideoState:%s", LIZ());
    }

    public C961340b0z(int i) {
        this.LIZ = i;
    }
}
