package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800600wqd {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1800600wqd) {
            return CheckNpe.checkEqual(((C1800600wqd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeAbilityService$AuthResult:%s,%s,%s,%s,%s", LIZ());
    }

    public C1800600wqd(String authCode, int i, List grantPermissions, List allPermissions, List selectPermissions) {
        Intrinsics.checkNotNullParameter(authCode, "authCode");
        Intrinsics.checkNotNullParameter(grantPermissions, "grantPermissions");
        Intrinsics.checkNotNullParameter(allPermissions, "allPermissions");
        Intrinsics.checkNotNullParameter(selectPermissions, "selectPermissions");
        this.LIZ = authCode;
        this.LIZIZ = grantPermissions;
        this.LIZJ = allPermissions;
        this.LIZLLL = selectPermissions;
        this.LJ = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1800600wqd(String str, List list, List list2, List list3, int i, int i2) {
        int i3 = i;
        List list4 = list3;
        this(str, (i2 & 16) != 0 ? 0 : i3, list, (i2 & 4) != 0 ? new ArrayList() : list2, (i2 & 8) != 0 ? new ArrayList() : list4);
    }
}
