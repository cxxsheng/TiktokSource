package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0k5D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309920k5D {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;

    public C1309920k5D() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1309920k5D) {
            return CheckNpe.checkEqual(((C1309920k5D) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeneralSearchAutoPlayController$CurVideoInfo:%s,%s,%s,%s", LIZ());
    }

    public C1309920k5D(int i) {
        this.LIZ = -1;
        this.LIZIZ = -1;
        this.LIZJ = "";
        this.LIZLLL = false;
    }
}
