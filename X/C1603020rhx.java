package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0rhx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603020rhx {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1603020rhx) {
            return CheckNpe.checkEqual(((C1603020rhx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Header:%s,%s", LIZ());
    }

    public C1603020rhx(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
