package X;

import androidx.collection.RenamedArrayMap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683240QkJ {
    public final RenamedArrayMap<String, Boolean> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C683240QkJ) {
            return CheckNpe.checkEqual(((C683240QkJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionUtils$PermissionCheckResult:%s,%s", LIZ());
    }

    public C683240QkJ(RenamedArrayMap<String, Boolean> permissionCheckResult, boolean z) {
        Intrinsics.checkNotNullParameter(permissionCheckResult, "permissionCheckResult");
        this.LIZ = permissionCheckResult;
        this.LIZIZ = z;
    }
}
