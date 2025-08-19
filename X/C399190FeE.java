package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399190FeE {
    public final String LIZ;
    public final Set<Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C399190FeE) {
            return CheckNpe.checkEqual(((C399190FeE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharedAlbumPermissionDialogController$PermissionData:%s,%s", LIZ());
    }

    public C399190FeE(String title, Set<Integer> permissionSet) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(permissionSet, "permissionSet");
        this.LIZ = title;
        this.LIZIZ = permissionSet;
    }
}
