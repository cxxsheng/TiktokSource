package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896860zLt {
    public static final /* synthetic */ int LIZLLL = 0;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    static {
        new C1896850zLs();
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1896860zLt) {
            return CheckNpe.checkEqual(((C1896860zLt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateLoadConfig:%s,%s,%s", LIZ());
    }

    public C1896860zLt(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
