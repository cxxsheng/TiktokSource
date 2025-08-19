package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405080Fnj {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405080Fnj) {
            return CheckNpe.checkEqual(((C405080Fnj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NavigationBarAttr:%s,%s", LIZ());
    }

    public C405080Fnj(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
