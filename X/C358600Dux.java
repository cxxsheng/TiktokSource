package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Dux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358600Dux {
    public final C0E6Y LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C358600Dux) {
            return CheckNpe.checkEqual(((C358600Dux) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FetchCallbackModel:%s,%s,%s", LIZ());
    }

    public C358600Dux(C0E6Y c0e6y, String str, String str2) {
        this.LIZ = c0e6y;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
