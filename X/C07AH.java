package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07AH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07AH {
    public static final /* synthetic */ int LIZJ = 0;
    public final User LIZ;
    public final UpdateUserReason LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C07AH) {
            return CheckNpe.checkEqual(((C07AH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserData:%s,%s", LIZ());
    }

    public C07AH(User user, UpdateUserReason updateUserReason) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(updateUserReason, "updateUserReason");
        this.LIZ = user;
        this.LIZIZ = updateUserReason;
    }
}
