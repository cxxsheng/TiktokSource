package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407660Frt {
    public final User LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C407660Frt) {
            return CheckNpe.checkEqual(((C407660Frt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseFriendsUpdateEvent:%s,%s", LIZ());
    }

    public C407660Frt(User user, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = i;
    }
}
