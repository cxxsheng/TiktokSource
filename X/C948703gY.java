package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03gY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C948703gY {
    public final boolean LIZ;
    public final Aweme LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C948703gY) {
            return CheckNpe.checkEqual(((C948703gY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevocableDislikeEvent:%s,%s", LIZ());
    }

    public C948703gY(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = z;
        this.LIZIZ = aweme;
    }
}
