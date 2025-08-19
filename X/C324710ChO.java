package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ChO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324710ChO {
    public String LIZ;
    public int LIZIZ;

    public C324710ChO() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C324710ChO) {
            return CheckNpe.checkEqual(((C324710ChO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollConfig:%s,%s", LIZ());
    }

    public C324710ChO(int i) {
        this.LIZ = "default";
        this.LIZIZ = 0;
    }
}
