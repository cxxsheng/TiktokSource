package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1746406lv {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1746406lv) {
            return CheckNpe.checkEqual(((C1746406lv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECLiteEntranceData:%s,%s", LIZ());
    }

    public C1746406lv(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
