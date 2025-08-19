package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Drv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356720Drv {
    public final C356740Drx<C355940Dqf> LIZ;
    public final C356740Drx<C357950Dtu> LIZIZ;

    public C356720Drv() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C356720Drv) {
            return CheckNpe.checkEqual(((C356720Drv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArchState:%s,%s", LIZ());
    }

    public C356720Drv(Object obj) {
        C356730Drw c356730Drw = new C356730Drw(null);
        C356730Drw c356730Drw2 = new C356730Drw(null);
        this.LIZ = c356730Drw;
        this.LIZIZ = c356730Drw2;
    }
}
