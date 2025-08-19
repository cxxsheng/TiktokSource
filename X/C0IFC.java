package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IFC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IFC {
    public final int LIZ;
    public final boolean LIZIZ;

    public C0IFC() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IFC) {
            return CheckNpe.checkEqual(((C0IFC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaterialCursor:%s,%s", LIZ());
    }

    public /* synthetic */ C0IFC(int i) {
        this(0, true);
    }

    public C0IFC(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
