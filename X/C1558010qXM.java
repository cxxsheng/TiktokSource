package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qXM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558010qXM {
    public String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public C1558010qXM() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1558010qXM) {
            return CheckNpe.checkEqual(((C1558010qXM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdRouterParams$OpenUrlData:%s,%s,%s,%s", LIZ());
    }

    public C1558010qXM(int i) {
        this.LIZ = "";
        this.LIZIZ = false;
        this.LIZJ = "";
        this.LIZLLL = false;
    }
}
