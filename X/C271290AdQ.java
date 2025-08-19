package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271290AdQ {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C271290AdQ) {
            return CheckNpe.checkEqual(((C271290AdQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultTabData:%s,%s,%s", LIZ());
    }

    public C271290AdQ(int i, int i2, String defaultTabSer) {
        Intrinsics.checkNotNullParameter(defaultTabSer, "defaultTabSer");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = defaultTabSer;
    }
}
