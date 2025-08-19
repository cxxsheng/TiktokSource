package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554560qRn {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;

    public C1554560qRn() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1554560qRn) {
            return CheckNpe.checkEqual(((C1554560qRn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRouterParams$LogData:%s,%s,%s,%s", LIZ());
    }

    public C1554560qRn(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = false;
    }
}
