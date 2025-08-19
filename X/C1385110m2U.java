package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m2U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385110m2U {
    public final List<User> LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1385110m2U) {
            return CheckNpe.checkEqual(((C1385110m2U) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DefaultFriends:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1385110m2U(List<? extends User> defaultFriendsList, boolean z, long j) {
        Intrinsics.checkNotNullParameter(defaultFriendsList, "defaultFriendsList");
        this.LIZ = defaultFriendsList;
        this.LIZIZ = z;
        this.LIZJ = j;
    }
}
