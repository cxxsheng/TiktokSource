package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920080zxL {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920080zxL) {
            return CheckNpe.checkEqual(((C1920080zxL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowStatusWatcher$FollowPair:%s,%s", LIZ());
    }

    public C1920080zxL(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = i;
    }
}
