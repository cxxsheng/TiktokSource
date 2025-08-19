package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594950NFa {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;

    public C594950NFa() {
        this(0, 0, null, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C594950NFa) {
            return CheckNpe.checkEqual(((C594950NFa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallDotCarryInfo:%s,%s,%s,%s", LIZ());
    }

    public C594950NFa(int i, int i2, String skipUrl, int i3) {
        skipUrl = (i3 & 1) != 0 ? "" : skipUrl;
        i = (i3 & 2) != 0 ? 0 : i;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        Intrinsics.checkNotNullParameter(skipUrl, "skipUrl");
        this.LIZ = skipUrl;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = false;
    }
}
