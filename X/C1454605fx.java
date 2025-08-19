package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.05fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1454605fx {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C1454605fx() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1454605fx) {
            return CheckNpe.checkEqual(((C1454605fx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenNewUserInfo:%s,%s,%s", LIZ());
    }

    public C1454605fx(int i) {
        this.LIZ = -1;
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
