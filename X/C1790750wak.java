package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790750wak {
    public final InterfaceC1790950wb4 LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1790750wak) {
            return CheckNpe.checkEqual(((C1790750wak) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzFilteredComponent:%s,%s,%s", LIZ());
    }

    public C1790750wak(int i, InterfaceC1790950wb4 fComponent, String causeMsg) {
        Intrinsics.checkNotNullParameter(fComponent, "fComponent");
        Intrinsics.checkNotNullParameter(causeMsg, "causeMsg");
        this.LIZ = fComponent;
        this.LIZIZ = i;
        this.LIZJ = causeMsg;
    }
}
