package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1987307jg {
    public final List<String> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1987307jg) {
            return CheckNpe.checkEqual(((C1987307jg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BDLocationImpl$getScenePermissionResult$ScenePermissionResult:%s,%s", LIZ());
    }

    public C1987307jg(List<String> grantedPermissionList, int i) {
        Intrinsics.checkNotNullParameter(grantedPermissionList, "grantedPermissionList");
        this.LIZ = grantedPermissionList;
        this.LIZIZ = i;
    }
}
