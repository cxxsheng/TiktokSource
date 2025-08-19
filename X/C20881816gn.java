package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20881816gn {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20881816gn) {
            return CheckNpe.checkEqual(((C20881816gn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPKLinkBizDataService$LinkTypeParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C20881816gn() {
        this(0, 0, 0, "", "");
    }

    public C20881816gn(int i, int i2, int i3, String theme, String connectionTypeFromLink) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(connectionTypeFromLink, "connectionTypeFromLink");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = theme;
        this.LJ = connectionTypeFromLink;
    }
}
