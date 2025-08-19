package X;

import com.bytedance.forest.model.Response;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896810zLo {
    public final String LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;
    public final String LIZLLL;
    public final Response LJ;
    public final boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1896810zLo() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, 63);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1896810zLo) {
            return CheckNpe.checkEqual(((C1896810zLo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FetchGeckoResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1896810zLo(String str, String str2, Throwable th, String str3, Response response, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = th;
        this.LIZLLL = str3;
        this.LJ = response;
        this.LJFF = z;
    }

    public /* synthetic */ C1896810zLo(String str, String str2, Throwable th, String str3, Response response, boolean z, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : th, (i & 8) != 0 ? null : str3, (i & 16) == 0 ? response : null, (i & 32) != 0 ? false : z);
    }
}
