package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19340510em {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19340510em) {
            return CheckNpe.checkEqual(((C19340510em) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RemoveFollowerReqParams:%s,%s", LIZ());
    }

    public C19340510em(String uid, String secUserId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.LIZ = uid;
        this.LIZIZ = secUserId;
    }
}
