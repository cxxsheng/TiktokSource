package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0JVI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JVI {
    public final int LIZ;
    public final String LIZIZ = "";
    public final String LIZJ = "";

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0JVI) {
            return CheckNpe.checkEqual(((C0JVI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageServiceImpl$Result:%s,%s,%s", LIZ());
    }

    public C0JVI(int i) {
        this.LIZ = i;
    }
}
