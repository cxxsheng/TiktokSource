package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003860c7Z {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1003860c7Z) {
            return CheckNpe.checkEqual(((C1003860c7Z) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyEnterExtraParams:%s,%s,%s", LIZ());
    }

    public C1003860c7Z(String freshType, String tabCity, String tabName) {
        Intrinsics.checkNotNullParameter(freshType, "freshType");
        Intrinsics.checkNotNullParameter(tabCity, "tabCity");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = freshType;
        this.LIZIZ = tabCity;
        this.LIZJ = tabName;
    }
}
