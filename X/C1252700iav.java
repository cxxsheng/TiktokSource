package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252700iav {
    public final C1251120iYN LIZ;
    public final C1148920ftX LIZIZ;
    public final InterfaceC1252720iax LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1252700iav) {
            return CheckNpe.checkEqual(((C1252700iav) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BizLaunchResult:%s,%s,%s", LIZ());
    }

    public C1252700iav(C1251120iYN c1251120iYN, C1148920ftX c1148920ftX, InterfaceC1252720iax interfaceC1252720iax) {
        this.LIZ = c1251120iYN;
        this.LIZIZ = c1148920ftX;
        this.LIZJ = interfaceC1252720iax;
    }
}
