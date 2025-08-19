package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882030yxy {
    public String LIZ;
    public String LIZIZ;
    public C1376530loe LIZJ;

    public C1882030yxy() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882030yxy) {
            return CheckNpe.checkEqual(((C1882030yxy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EraseUploadMaskDagNet$UploadMaskTaskShareData:%s,%s,%s", LIZ());
    }

    public C1882030yxy(int i) {
        C1376530loe c1376530loe = new C1376530loe(0);
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = c1376530loe;
    }
}
