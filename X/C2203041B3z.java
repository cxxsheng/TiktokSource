package X;

import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203041B3z implements InterfaceC534800KrT {
    public final PullType LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLRefreshRecallMarkEvent:%s", this.LIZ);
    }

    public C2203041B3z(PullType pullType) {
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        this.LIZ = pullType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2203041B3z)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2203041B3z) obj).LIZ}, new Object[]{this.LIZ});
    }
}
