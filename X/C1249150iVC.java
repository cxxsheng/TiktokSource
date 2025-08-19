package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iVC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249150iVC {
    public String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public C1249150iVC() {
        this(null, null, null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249150iVC) {
            return CheckNpe.checkEqual(((C1249150iVC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReasonablePermissionManager$RequestPermissionEntry:%s,%s,%s,%s", LIZ());
    }

    public C1249150iVC(String str, String str2, String str3, int i) {
        int i2;
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        str3 = (i & 8) != 0 ? "" : str3;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i2;
        this.LIZLLL = str3;
    }
}
