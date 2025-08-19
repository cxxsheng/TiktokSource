package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820380W0b {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C820380W0b) {
            return CheckNpe.checkEqual(((C820380W0b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingAndFollowerPermissionItem:%s,%s,%s,%s,%s", LIZ());
    }

    public C820380W0b(int i, String permissionText, String title, String desc, int i2) {
        Intrinsics.checkNotNullParameter(permissionText, "permissionText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = i;
        this.LIZIZ = permissionText;
        this.LIZJ = title;
        this.LIZLLL = desc;
        this.LJ = i2;
    }
}
