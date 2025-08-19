package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b4G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963370b4G {
    public final int LIZ;
    public final String LIZIZ;

    public C963370b4G() {
        this(0, 3);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963370b4G) {
            return CheckNpe.checkEqual(((C963370b4G) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ApiControlHolder$CheckResult:%s,%s", LIZ());
    }

    public C963370b4G(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C963370b4G(int i, int i2) {
        String str;
        i = (i2 & 1) != 0 ? 0 : i;
        if ((i2 & 2) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(i, str);
    }
}
