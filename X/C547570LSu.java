package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547570LSu {
    public boolean LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;

    public C547570LSu() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547570LSu) {
            return CheckNpe.checkEqual(((C547570LSu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UploadResult:%s,%s,%s,%s", LIZ());
    }

    public C547570LSu(int i) {
        this.LIZ = false;
        this.LIZIZ = "";
        this.LIZJ = 0L;
        this.LIZLLL = "";
    }
}
