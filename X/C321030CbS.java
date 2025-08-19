package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0CbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321030CbS {
    public final int LIZ;
    public final Object LIZIZ;
    public Map<String, ? extends Object> LIZJ;

    public C321030CbS() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C321030CbS) {
            return CheckNpe.checkEqual(((C321030CbS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForConfigValue:%s,%s,%s", LIZ());
    }

    public C321030CbS(int i, Object obj) {
        this.LIZ = i;
        this.LIZIZ = obj;
        this.LIZJ = null;
    }
}
