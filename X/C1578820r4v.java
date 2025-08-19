package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.api.asr.UserActionType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578820r4v {
    public final IBaseUser LIZ;
    public final long LIZIZ;
    public final UserActionType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1578820r4v) {
            return CheckNpe.checkEqual(((C1578820r4v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserAction:%s,%s,%s", LIZ());
    }

    public C1578820r4v(IBaseUser user, long j, UserActionType type) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = user;
        this.LIZIZ = j;
        this.LIZJ = type;
    }
}
