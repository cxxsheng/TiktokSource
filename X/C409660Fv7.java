package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409660Fv7<T> {
    public final int LIZ;
    public final String LIZIZ;
    public final T LIZJ;

    public C409660Fv7() {
        this(0, null, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409660Fv7) {
            return CheckNpe.checkEqual(((C409660Fv7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResultData:%s,%s,%s", LIZ());
    }

    public C409660Fv7(int i, String str, Object obj, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        str = (i2 & 2) != 0 ? null : str;
        obj = (i2 & 4) != 0 ? (T) null : obj;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = (T) obj;
    }
}
